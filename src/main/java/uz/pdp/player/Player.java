package uz.pdp.player;

import uz.pdp.info.Information;

public class Player implements Information {

    private String nameOfPlayer;
    private String sportType;
    private int numberPosition;
    private String teamName;

    public Player(String nameOfPlayer, String sportType, int numberPosition, String teamName) {
        this.nameOfPlayer = nameOfPlayer;
        this.sportType = sportType;
        this.numberPosition = numberPosition;
        this.teamName = teamName;
    }

    public String getNameOfPlayer() {
        return nameOfPlayer;
    }

    public String getSportType() {
        return sportType;
    }

    public int getNumberPosition() {
        return numberPosition;
    }

    @Override
    public String getTeamName() {
        return teamName;
    }

    @Override
    public String getInfo() {
        return "Player: " + nameOfPlayer +
                ", Sport: " + sportType +
                ", Position: " + numberPosition +
                ", Team: " + teamName;
    }
}
