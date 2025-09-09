package racestrategy;

public class Tyre {
    
    private String tyreBrand = "Pirelli";
    private String tyreType;
    private double lapTime;
    private double degradationRate;
    private double maxLaps;
    private int degradationStart;

    public Tyre(String tyreType, double lapTime, double degradationRate, double maxLaps, int degradationStart) {
        this.tyreType = tyreType;
        this.lapTime = lapTime;
        this.degradationRate = degradationRate;
        this.maxLaps = maxLaps;
        this.degradationStart = degradationStart;
    }

    public String getTyreType() {
        return tyreType;
    }

    public void setTyreType(String tyreType) {
        this.tyreType = tyreType;
    }

    public double getLapTime() {
        return lapTime;
    }

    public void setLapTime(double lapTime) {
        this.lapTime = lapTime;
    }

    public double getDegradationRate() {
        return degradationRate;
    }

    public void setDegradationRate(double degradationRate) {
        this.degradationRate = degradationRate;
    }

    public double getMaxLaps() {
        return maxLaps;
    }

    public void setMaxLaps(double maxLaps) {
        this.maxLaps = maxLaps;
    }

    public int getDegradationStart() {
        return degradationStart;
    }

    public void setDegradationStart(int degradationStart) {
        this.degradationStart = degradationStart;
    }
    
    public double tyreDegradation(int lap, double lapTime) {
        if(lap >= degradationStart) {
            lapTime += degradationRate;
        }
        return lapTime;
    }
      
}
