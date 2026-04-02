public class Driver {
    private String name;
    private String team;
    private double podiums;
    private double wins;
    private double champPoints;
    
    public Driver(String name, String team, double podiums, double wins, double champPoints) {
        this.name = name;
        this.team = team;
        this.podiums = podiums;
        this.wins = wins;
        this.champPoints = champPoints;
    }

    public String getName() {
        return name;
    }

    public String getTeam() {
        return team;
    }

    public double getPodiums() {
        return podiums;
    }

    public double getWins() {
        return wins;
    }

    public double getChampPoints() {
        return champPoints;
    }

    @Override
    public String toString() {
        return "Driver " + name + ", for " + team + ", with " +podiums+ " podiums, " 
                +wins+ " race wins and "+champPoints+" Championship Points";
    }

    


    

    
}
