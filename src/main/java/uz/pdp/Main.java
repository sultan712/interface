package uz.pdp;

import uz.pdp.info.Information;
import uz.pdp.player.GoalKeeper;
import uz.pdp.player.PointGuard;
import uz.pdp.player.Setter;

public class Main {

    public static void main(String[] args) {

        Information gk = new GoalKeeper(
                "Alisson", 1, "Liverpool",
                0, 1, 0, 120);

        Information setter = new Setter(
                "Bruno", 3, "Brazil",
                200, 85);

        Information guard = new PointGuard(
                "Curry", 30, "Warriors",
                500, 300);

        System.out.println(gk.getInfo());
        System.out.println("Team: " + gk.getTeamName());

        System.out.println(setter.getInfo());
        System.out.println(guard.getInfo());
    }
}
