import javax.swing.*;

public class GridButton extends JButton {

    private String status;
    private String boatClaim;

    public GridButton() {
        super();
        this.status = "empty";
        this.boatClaim = "";
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public String getBoatClaim() { return boatClaim; }

    public void setBoatClaim(String boatClaim) { this.boatClaim = boatClaim; }
}
