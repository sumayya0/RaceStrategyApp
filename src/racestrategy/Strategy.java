package racestrategy;

import java.util.Scanner;
import java.util.ArrayList;

public class Strategy {
    int strategyID;
    int totalLaps = 68;
    int remainingLaps = totalLaps;
    double totalTime;
    int currentLap;
    ArrayList<Tyre> newTyre = new ArrayList<>();
    ArrayList<Stint> newStint = new ArrayList<>();
    
    public void addStint(Scanner sc) {
        int tyreChoice = 0;
        
        while (tyreChoice != 1 && tyreChoice != 2 && tyreChoice != 3) {
            
            System.out.println("Choose your tyre wisely: ");
            System.out.println("1) Soft (Max - 15 laps)");
            System.out.println("2) Medium (Max - 25 laps)");
            System.out.println("3) Hard (Max - 40 laps");

            tyreChoice = sc.nextInt();
            switch (tyreChoice) {
                case 1:
                    System.out.println("You chose a soft tyre!");
                    newTyre.add(new SoftTyre("Soft", 63.7, 0.08, 15, 2));
                    break;
                case 2:
                    System.out.println("You chose a medium tyre!");
                    newTyre.add(new MediumTyre("Medium", 64.3, 0.05, 25, 4));
                    break;
                case 3:
                    System.out.println("You chose a hard tyre!");
                    newTyre.add(new HardTyre("Hard", 65.2, 0.03, 40, 6));
                    break;
                default:
                    System.out.println("Invalid Choice! Please try again.");
            }
            
        }
        
        System.out.print("How many laps will this stint be? ");
        int laps = sc.nextInt();
        sc.nextLine();
        
        Tyre chosenTyre = newTyre.get(newTyre.size()-1);
        double lapTime = chosenTyre.getLapTime();

            while (laps > chosenTyre.getMaxLaps() || laps <= 0 || laps > remainingLaps) {
                if (laps > chosenTyre.getMaxLaps()) {
                    System.out.println(chosenTyre.getTyreType() + " tyres can only be used for " + chosenTyre.getMaxLaps() + " laps!");
                }
                else if (laps > remainingLaps) {
                    System.out.println("You only have " + remainingLaps + " laps remaining");
                }
                else {
                    System.out.println("Invalid lap count! Must be a number greater than 0.");
                }    
                System.out.println("Enter laps again >> ");
                laps = sc.nextInt();
                sc.nextLine();
            }
       
        System.out.println("Current Stint: " + chosenTyre.getTyreType() + " tyres for " + laps + " laps.");
        remainingLaps -= laps;
        System.out.println(remainingLaps + " laps remaining!");
        
        
        double stintTime = 0;
        ArrayList<Double> lapTimes = new ArrayList<>();
        for (int i = 1; i <= laps; i++) {
           lapTime = chosenTyre.tyreDegradation(i, lapTime);
           totalTime += lapTime;
           stintTime += lapTime;
           currentLap++;
           lapTimes.add(lapTime);
        }
        newStint.add(new Stint(chosenTyre, laps, stintTime, lapTimes));
        System.out.println("Stint Saved");
    }
    
    public void addPitstop() {
        totalTime += 25;
    }

    public void stintLoop(Scanner sc, ArrayList<Strategy> newStrategy) {
        
        while(remainingLaps > 0) {
            addStint(sc);
            if(remainingLaps > 0) {
                addPitstop();
            }
        }
        strategyID = newStrategy.size() + 1;
        System.out.printf("Strategy %d saved! Total time: %.2f minutes. %n", strategyID, (totalTime/60));
    }
    
    public void displayStrategy(ArrayList<Strategy> newStrategy) {
        
        if(newStrategy.size() <= 0) {
            System.out.println("There are currently no recorded strategies.");
        }
        else {
            
            System.out.println("ALL STRATEGIES");
            System.out.println("--------------------------");

            for (Strategy strategy : newStrategy) {
                System.out.println("Strategy " + strategy.getStrategyID() + ": ");
                for (Stint stint : strategy.newStint) {
                    System.out.println(stint);
                    System.out.println("Pitstop: 25 seconds");
                }
                System.out.printf("Total time: %.2f minutes. %n", (strategy.totalTime/60));
                System.out.println("--------------------------");
            }
            
        }
        
    }

    public int getStrategyID() {
        return strategyID;
    }

    public ArrayList<Stint> getNewStint() {
        return newStint;
    }
    
    public void bestStrategy(ArrayList<Strategy> newStrategy) {
        
        if(newStrategy.size() <= 0) {
            System.out.println("There are currently no recorded strategies.");
        }
        else {
            
            Strategy best = newStrategy.get(0);
        
            for (Strategy current : newStrategy) {
                if(current.totalTime < best.totalTime) {
                    best = current;
                }
            }

            System.out.printf("The best strategy is Strategy %d with a total time of %.2f minutes. %n", best.getStrategyID(), (best.totalTime/60));

        }
        
    }
    
    public void displayLapDetails(Scanner sc, ArrayList<Strategy> newStrategy) {
        
        if(newStrategy.size() <= 0) {
            System.out.println("There are currently no recorded strategies.");
        }
        else {
            System.out.print("Enter the ID to view lap details: ");
            int strategyID = sc.nextInt();
            sc.nextLine();

            if(strategyID <= 0 || strategyID > newStrategy.size()) {
                System.out.println("Invalid strategy ID!");
                return;
            }

            Strategy strategy = newStrategy.get(strategyID - 1);

            System.out.println("Lap Details for Strategy " + strategyID + ":");
            int stintCounter = 1;
            int lapCounter = 1;

            for (Stint stint : strategy.getNewStint()) {

                System.out.println("-----------------------------------------------------------------------");
                System.out.println("Stint " + stintCounter + " on a " + stint.getTyre().getTyreType() + " tyre:");
                System.out.println("-----------------------------------------------------------------------");
                ArrayList<Double> laps = stint.getLapTimes();
                stintCounter++;

                for (double lap : laps) {
                    System.out.printf("Lap %d: %.3f seconds %n", lapCounter, lap);
                    lapCounter++;
                }

            }
            System.out.println("-----------------------------------------------------------------------");
            System.out.printf("Total Time: %.2f minutes. %n", strategy.totalTime/60);
            System.out.println("-----------------------------------------------------------------------");
            }
    }  
}
