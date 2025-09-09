package racestrategy;

public class HardTyre extends Tyre{
    
    public HardTyre(String tyreType, double lapTime, double degradationRate, double maxLaps, int degradationStart) {
        super(tyreType, lapTime, degradationRate, maxLaps, degradationStart);
        
        this.setTyreType("Hard");
        this.setLapTime(65.2);
        this.setDegradationRate(0.03);
        this.setMaxLaps(40);
        this.setDegradationStart(6);
        
    }
    
}
