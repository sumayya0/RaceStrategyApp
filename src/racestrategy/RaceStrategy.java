package racestrategy;

import java.util.ArrayList;
import java.util.Scanner;

public class RaceStrategy {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        ArrayList<Driver> newDriver = new ArrayList<>();
        ArrayList<Strategy> newStrategy = new ArrayList<>();
        boolean running = true;
        
        System.out.println("Calculate the best tyre strategy for the Kyalami Grand Prix (68 laps)");
        System.out.println("---------------------------------------------------------------------------");
        
        launchOrExit(sc, running, newDriver, newStrategy);
        sc.close();
        
    }
    
    public static void launchOrExit(Scanner sc, boolean running, ArrayList<Driver> newDriver, ArrayList<Strategy> newStrategy) {
        chooseDriver(sc, newDriver);
        while(running) {
            System.out.println("Enter (1) to launch menu or any other key to exit");
            String userInput = sc.nextLine();

            if(userInput.equalsIgnoreCase("1")) {
               
                int choice = displayMenu(sc);
                chooseFromMenu(sc, choice, newStrategy);
            }
            else {
                System.out.println("Exiting App. Goodbye!");
                running = false;
            }
        }
    }
    
    public static void chooseDriver(Scanner sc, ArrayList<Driver> newDriver) {
        System.out.println("Before starting, fill in your driver details below:");
        System.out.println("**Please note: This will not affect your race strategy.**");
        
        System.out.print("Driver Name: ");
        String driverName = sc.nextLine();
        
        System.out.print("Driver Number: ");
        int driverNumber = sc.nextInt();
        sc.nextLine();
        
        System.out.print("Team Name: ");
        String teamName = sc.nextLine();
        
        System.out.print("Team Colours: ");
        String teamColours = sc.nextLine();
        
        newDriver.add(new Driver(driverName, driverNumber, teamName, teamColours));
        
    }
    
    public static int displayMenu(Scanner sc) {
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Create a new strategy");
        System.out.println("(2) Calculate the best strategy");
        System.out.println("(3) Display lap details");
        System.out.println("(4) Display summary of all strategies");
        System.out.println("(5) Exit Application");
        
        int choice = sc.nextInt();
        sc.nextLine();
        
        return choice;
    }
    
    public static void chooseFromMenu(Scanner sc, int choice, ArrayList<Strategy> newStrategy) {
        
        Strategy strategy = new Strategy();
        
        switch(choice) {
            
            case 1:
                strategy.stintLoop(sc, newStrategy);
                newStrategy.add(strategy);
                break;
            case 2:
                strategy.bestStrategy(newStrategy);
                break;
            case 3:
                strategy.displayLapDetails(sc, newStrategy);
                break;
            case 4:
                strategy.displayStrategy(newStrategy);
                break;
            case 5:
                System.out.println("Exiting App. Goodbye!");
                System.exit(0);
        }
        
    }
    
}