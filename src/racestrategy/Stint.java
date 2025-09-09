package racestrategy;

import java.util.ArrayList;

public class Stint {
    
    private Tyre tyre;
    private int laps;
    private double stintTime;
    private ArrayList<Double> lapTimes;

    public Stint(Tyre tyre, int laps, double stintTime, ArrayList<Double> lapTimes) {
        this.tyre = tyre;
        this.laps = laps;
        this.stintTime = stintTime;
        this.lapTimes = lapTimes;
    }

    public Tyre getTyre() {
        return tyre;
    }

    public int getLaps() {
        return laps;
    }

    public double getStintTime() {
        return stintTime;
    }

    public ArrayList<Double> getLapTimes() {
        return lapTimes;
    }
    
    //OpenAI. 2025
    @Override
    public String toString() {
        return "Stint: " + 
                tyre.getTyreType() + " tyre" +
                " | Laps: " + laps +
                " | Time: " + String.format("%.3f", (stintTime/60)) + " minutes";
    }
    
}
