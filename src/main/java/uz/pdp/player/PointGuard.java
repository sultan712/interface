package uz.pdp.player;

public class PointGuard extends BasketballPlayer {

    private int countOfGuard;

    public PointGuard(String name, int position, String team,
                      int goals, int guard) {
        super(name, position, team, goals);
        this.countOfGuard = guard;
    }

    @Override
    public String getInfo() {
        return super.getInfo() +
                ", Guard actions: " + countOfGuard;
    }
}
