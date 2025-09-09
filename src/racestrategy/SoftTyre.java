package racestrategy;

public class SoftTyre extends Tyre{
    
    public SoftTyre(String tyreType, double lapTime, double degradationRate, double maxLaps, int degradationStart) {
        super(tyreType, lapTime, degradationRate, maxLaps, degradationStart);
        
        this.setTyreType("Soft");
        this.setLapTime(63.7);
        this.setDegradationRate(0.08);
        this.setMaxLaps(15);
        this.setDegradationStart(2);
        
    }
    
}
