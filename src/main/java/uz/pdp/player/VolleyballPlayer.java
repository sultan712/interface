package uz.pdp.player;

public class VolleyballPlayer extends Player {

    private int numberOfPoints;

    public VolleyballPlayer(String name, int position, String team, int points) {
        super(name, "Volleyball", position, team);
        this.numberOfPoints = points;
    }

    @Override
    public String getInfo() {
        return super.getInfo() +
                ", Points: " + numberOfPoints;
    }
}
