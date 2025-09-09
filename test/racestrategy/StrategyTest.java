package racestrategy;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import org.junit.Test;
import static org.junit.Assert.*;

public class StrategyTest {
    
    public StrategyTest() {
    }
    
    @Test
    public void testAddStint_Valid() {
        
        Strategy strategy = new Strategy();
        ArrayList<Strategy> strategies = new ArrayList<>();
        
        String input = "1\n10\n";
        Scanner sc = new Scanner(new ByteArrayInputStream(input.getBytes()));
        
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        
        strategy.addStint(sc);
        
        assertEquals(1, strategy.getNewStint().size());
        assertEquals("Soft", strategy.getNewStint().get(0).getTyre().getTyreType());
        assertEquals(10, strategy.getNewStint().get(0).getLaps());
        
        String output = outputStream.toString();
        assertTrue(output.contains("You chose a soft tyre!"));
        assertTrue(output.contains("Current Stint: Soft tyres for 10 laps."));
        
    }

    @Test
    public void testAddStint_Invalid() {
        
        Strategy strategy = new Strategy();
        
        String input = "1\n20\n10\n";
        Scanner sc = new Scanner(new ByteArrayInputStream(input.getBytes()));
        
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        
        strategy.addStint(sc);
        
        String output = outputStream.toString();
        assertTrue(output.contains("Soft tyres can only be used for 15.0 laps!"));
        assertEquals(10, strategy.getNewStint().get(0).getLaps());
        
    }

    @Test
    public void testDisplayStrategy_Valid() {
        
        
        
    }
    
    @Test
    public void testDisplayStrategy_Invalid() {
    }

    @Test
    public void testBestStrategy() {
    }

    @Test
    public void testDisplayLapDetails_Valid() {
        
        Strategy strategy = new Strategy();
        
        String input = "1\n3\n";
        Scanner sc = new Scanner(new ByteArrayInputStream(input.getBytes()));
        strategy.addStint(sc);
        
        ArrayList<Strategy> strategies = new ArrayList<>();
        strategies.add(strategy);
        
        String ID_Input = "1\n";
        Scanner scID = new Scanner(new ByteArrayInputStream(ID_Input.getBytes()));
        
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        
        strategy.displayLapDetails(scID, strategies);
        
        String output = outputStream.toString();
        assertTrue(output.contains("Lap Details for Strategy 1:"));
        assertTrue(output.contains("Soft tyre"));
        assertTrue(output.contains("Lap 1:"));
        
    }
    
    @Test
    public void testDisplayLapDetails_Invalid() {
        
        Strategy strategy = new Strategy();
        ArrayList<Strategy> strategies = new ArrayList<>();
        
        String ID_Input = "1\n";
        Scanner scID = new Scanner(new ByteArrayInputStream(ID_Input.getBytes()));
        
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        
        strategy.displayLapDetails(scID, strategies);
        
        String output = outputStream.toString();
        assertTrue(output.contains("Invalid strategy ID!"));
        
    }

}