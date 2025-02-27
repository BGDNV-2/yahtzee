package de.uniks.pmws2425.yahtzee.service;

import de.uniks.pmws2425.yahtzee.model.Dice;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CalculateFullHouseTest {
    GameService gameService = new GameService(false);
    List<Dice> diceList = gameService.getDices();

    // for the dices - it will be a simulated "roll" - the dice numbers will be set manually

    @Test
    public void calculateFullHouseTwoThreeTest() {
        // the method calculateFullHouse should recognize the full house in the form of x,x,x,y,y (x is smaller than y), and it should return 25 points
        // if not, the method should return zero points
        diceList.getFirst().setNumber(1);
        diceList.get(1).setNumber(6);
        diceList.get(2).setNumber(1);
        diceList.get(3).setNumber(6);
        diceList.get(4).setNumber(1);
        int result = gameService.calculateFullHouse();
        Assertions.assertEquals(25, result);

        diceList.getFirst().setNumber(1);
        diceList.get(1).setNumber(2);
        diceList.get(2).setNumber(1);
        diceList.get(3).setNumber(6);
        diceList.get(4).setNumber(1);
        result = gameService.calculateFullHouse();
        Assertions.assertEquals(0, result);
    }

    @Test
    public void calculateFullHouseThreeTwoTest() {
        // as the first test method - the method calculateFullHouse should recognize the full house in the form of x,x,y,y,y (x is smaller than y), and it should return 25 points
        // if not, the method should return zero points
        diceList.getFirst().setNumber(1);
        diceList.get(1).setNumber(3);
        diceList.get(2).setNumber(3);
        diceList.get(3).setNumber(1);
        diceList.get(4).setNumber(1);
        int result = gameService.calculateFullHouse();
        Assertions.assertEquals(25, result);

        diceList.getFirst().setNumber(1);
        diceList.get(1).setNumber(2);
        diceList.get(2).setNumber(1);
        diceList.get(3).setNumber(3);
        diceList.get(4).setNumber(1);
        result = gameService.calculateFullHouse();
        Assertions.assertEquals(0, result);
    }

    @Test
    public void calculateFullHouseTest() {
        // as the first test method - the method calculateFullHouse should recognize the full house in the form of x,x,y,y,y (x is smaller than y), and it should return 25 points
        // if not, it should return zero points
        diceList.getFirst().setNumber(5);
        diceList.get(1).setNumber(5);
        diceList.get(2).setNumber(5);
        diceList.get(3).setNumber(1);
        diceList.get(4).setNumber(1);
        int result = gameService.calculateFullHouse();
        Assertions.assertEquals(25, result);

        diceList.getFirst().setNumber(2);
        diceList.get(1).setNumber(2);
        diceList.get(2).setNumber(4);
        diceList.get(3).setNumber(4);
        diceList.get(4).setNumber(2);
        result = gameService.calculateFullHouse();
        Assertions.assertEquals(25, result);

        // here we have a yahtzee, so the method should not recognize a full house - so it returns zero points
        diceList.getFirst().setNumber(3);
        diceList.get(1).setNumber(3);
        diceList.get(2).setNumber(3);
        diceList.get(3).setNumber(3);
        diceList.get(4).setNumber(3);
        result = gameService.calculateFullHouse();
        Assertions.assertEquals(0, result);
    }

}
