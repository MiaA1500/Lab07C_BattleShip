import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class BattleshipFrame extends JFrame {

    JPanel mainPnl;

    JPanel topPnl;
    JLabel title;

    JPanel centerPnl;
    Board board;

    JLabel hitLabel;
    JLabel missLabel;
    JLabel missCounter;
    JLabel strikeLabel;

    JPanel botPnl;
    JButton quit;
    JButton reset;

    public BattleshipFrame() {

        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());

        createTopPanel();
        mainPnl.add(topPnl, BorderLayout.NORTH);

        createCenterPanel();
        mainPnl.add(centerPnl, BorderLayout.CENTER);

        createBottomPanel();
        mainPnl.add(botPnl, BorderLayout.SOUTH);

        add(mainPnl);
        setSize(700, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

    }

    private void createTopPanel() {
        topPnl = new JPanel();
        title = new JLabel("Battleship");

        topPnl.add(title);
    }

    private void createCenterPanel() {
        centerPnl = new JPanel();
        centerPnl.setLayout(new GridLayout(10, 10));

        board = new Board();

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                centerPnl.add(board.grid[row][col]);
            }
        }


    }

    private void createBottomPanel() {
        botPnl = new JPanel();

        hitLabel = new JLabel("Hits: 0");
        missLabel = new JLabel("Misses: 0");
        strikeLabel = new JLabel("Strikes: 0");
        missCounter = new JLabel("Miss Counter: 0");

        botPnl.add(hitLabel);
        botPnl.add(missLabel);
        botPnl.add(missCounter);
        botPnl.add(strikeLabel);

        board.setLabels(hitLabel, missLabel, missCounter, strikeLabel);

        quit = new JButton("Quit");
        quit.addActionListener((ActionEvent _) -> {
            JOptionPane optionPane = new JOptionPane();
            int exit = JOptionPane.showConfirmDialog(optionPane, "Do you want to exit?", "Exit", JOptionPane.YES_NO_OPTION);

            if  (exit == JOptionPane.YES_OPTION){
                System.exit(0);
            }
        });

        reset = new JButton("Reset");
        reset.addActionListener((ActionEvent _) -> {
            JOptionPane optionPane = new JOptionPane();
            int reset = JOptionPane.showConfirmDialog(optionPane, "Do you want to reset the current game?", "Reset", JOptionPane.YES_NO_OPTION);

            if  (reset == JOptionPane.YES_OPTION){
                board.clearBoard();
            }
        });

        botPnl.add(quit);
        botPnl.add(reset);
    }

}
