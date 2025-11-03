import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.Random;

public class Board {

    GridButton[][] grid;
    Random random;

    int turnNumber;
    int hitNumber;
    int missNumber;

    int missCounter;
    int strikeCounter;

    int[] shipSizes;

    int ship1Health;
    int ship2Health;
    int ship3Health;
    int ship4Health;
    int ship5Health;

    JLabel hitLabel;
    JLabel missLabel;
    JLabel missCounterLabel;
    JLabel strikeLabel;

    public Board(){
        this.turnNumber = 0;
        this.grid = new GridButton[10][10];
        this.random = new Random();
        this.ship1Health = 0;
        this.ship2Health = 0;
        this.ship3Health = 0;
        this.ship4Health = 0;
        this.ship5Health = 0;

        for( int row = 0; row < 10; row++)
            for(int col= 0; col < 10; col++)
            {
                grid[row][col] = new GridButton();
                grid[row][col].setText(" ");

                grid[row][col].addActionListener(
                        (ActionEvent e) -> {
                            GridButton btn = (GridButton) e.getSource();

                            if (btn.getStatus().equals("empty")){

                                turnNumber++;

                                if (!btn.getBoatClaim().isEmpty()){
                                    btn.setStatus("hit");
                                    btn.setText("Hit!");
                                    hitNumber++;
                                    missCounter = 0;

                                    missCounterLabel.setText("Miss Counter: 0");

                                    hitLabel.setText("Hits: " + hitNumber);

                                    String shipName = btn.getBoatClaim();

                                    switch (shipName) {
                                        case "Ship0" -> {
                                            ship1Health++;
                                            if (ship1Health == 5) {
                                                JOptionPane.showMessageDialog(null, "A ship has been sunk!");
                                            }
                                        }
                                        case "Ship1" -> {
                                            ship2Health++;
                                            if (ship2Health == 4) {
                                                JOptionPane.showMessageDialog(null, "A ship has been sunk!");
                                            }
                                        }
                                        case "Ship2" -> {
                                            ship3Health++;
                                            if (ship3Health == 3) {
                                                JOptionPane.showMessageDialog(null, "A ship has been sunk!");
                                            }
                                        }
                                        case "Ship3" -> {
                                            ship4Health++;
                                            if (ship4Health == 3) {
                                                JOptionPane.showMessageDialog(null, "A ship has been sunk!");
                                            }
                                        }
                                        case "Ship4" -> {
                                            ship5Health++;
                                            if (ship5Health == 2) {
                                                JOptionPane.showMessageDialog(null, "A ship has been sunk!");
                                            }
                                        }
                                    }

                                    if (hitNumber == 17){
                                        JOptionPane optionPane = new JOptionPane();
                                        int playAgain = JOptionPane.showConfirmDialog(optionPane, "All ships have been sunk! You win! \nWould you like to play again?", "Winner!", JOptionPane.YES_NO_OPTION);

                                        if  (playAgain == JOptionPane.YES_OPTION){
                                            clearBoard();
                                        }else{
                                            System.exit(0);
                                        }
                                    }

                                }else{
                                    btn.setStatus("miss");
                                    btn.setText("Miss!");
                                    missNumber++;
                                    missCounter++;

                                    missLabel.setText("Misses: " + missNumber);
                                    missCounterLabel.setText("Miss Counter: " + missCounter);

                                    if (missCounter == 5){
                                        missCounter = 0;
                                        strikeCounter++;
                                        strikeLabel.setText("Strikes: " + strikeCounter);
                                        missCounterLabel.setText("Miss Counter: 0");
                                        if (strikeCounter == 3){
                                            JOptionPane optionPane = new JOptionPane();
                                            int playAgain = JOptionPane.showConfirmDialog(optionPane, "Strike three! You lose! \nWould you like to play again?", "Strike Three!", JOptionPane.YES_NO_OPTION);

                                            if  (playAgain == JOptionPane.YES_OPTION){
                                                clearBoard();
                                            }else{
                                                System.exit(0);
                                            }

                                        }

                                    }
                                }
                            }
                        });

            }

        placeShips();

    }

    private void placeShips(){
        shipSizes = new int[]{5,4,3,3,2};

        for(int i = 0; i < shipSizes.length; i++){
            int shipSize = shipSizes[i];

            boolean placed = false;
            while (!placed) {
                boolean horizontal = random.nextBoolean();
                int row = random.nextInt(10);
                int col = random.nextInt(10);

                if (canPlaceShip(row, col, shipSize, horizontal)) {
                    if (horizontal) {
                        for (int c = col; c < col + shipSize; c++) {
                            grid[row][c].setBoatClaim("Ship" + i);
                        }
                    } else {
                        for (int r = row; r < row + shipSize; r++) {
                            grid[r][col].setBoatClaim("Ship" + i);
                        }
                    }
                    placed = true;
                }
            }

        }


    }

    private boolean canPlaceShip(int row, int col, int length, boolean horizontal) {
        if (horizontal) {
            if (col + length > 10) return false;
            for (int c = col; c < col + length; c++) {
                if (!grid[row][c].getBoatClaim().isEmpty()) return false;
            }
        } else {
            if (row + length > 10) return false;
            for (int r = row; r < row + length; r++) {
                if (!grid[r][col].getBoatClaim().isEmpty()) return false;
            }
        }
        return true;
    }

    public void clearBoard()
    {
        for(int row=0; row < 10; row++)
        {
            for(int col=0; col < 10; col++)
            {
                grid[row][col].setText(" ");
                grid[row][col].setStatus("empty");
                grid[row][col].setBoatClaim("");
            }
        }

        turnNumber = 0;
        hitNumber = 0;
        missNumber = 0;
        strikeCounter = 0;
        missCounter = 0;
        ship1Health = 0;
        ship2Health = 0;
        ship3Health = 0;
        ship4Health = 0;
        ship5Health = 0;

        strikeLabel.setText("Strikes: 0");
        hitLabel.setText("Hits: 0");
        missLabel.setText("Misses: 0");

        placeShips();

    }

    public void setLabels(JLabel hitLabel,  JLabel missLabel, JLabel missCounter, JLabel strikeLabel){
        this.hitLabel = hitLabel;
        this.missLabel = missLabel;
        this.strikeLabel = strikeLabel;
        this.missCounterLabel = missCounter;
    }

}
