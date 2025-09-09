package racestrategy;

public class MediumTyre extends Tyre{
    
    public MediumTyre(String tyreType, double lapTime, double degradationRate, double maxLaps, int degradationStart) {
        super(tyreType, lapTime, degradationRate, maxLaps, degradationStart);
        
        this.setTyreType("Medium");
        this.setLapTime(64.3);
        this.setDegradationRate(0.05);
        this.setMaxLaps(25);
        this.setDegradationStart(4);
        
    }
    
    
}
