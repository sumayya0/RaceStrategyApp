package racestrategy;

public class Driver {
    
    String driverName;
    int driverNumber;
    String teamName;
    String teamColours;

    public Driver(String driverName, int driverNumber, String teamName, String teamColours) {
        this.driverName = driverName;
        this.driverNumber = driverNumber;
        this.teamName = teamName;
        this.teamColours = teamColours;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public int getDriverNumber() {
        return driverNumber;
    }

    public void setDriverNumber(int driverNumber) {
        this.driverNumber = driverNumber;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getTeamColours() {
        return teamColours;
    }

    public void setTeamColours(String teamColours) {
        this.teamColours = teamColours;
    }
    
}
