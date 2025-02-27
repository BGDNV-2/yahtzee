package de.uniks.pmws2425.yahtzee.service;

import de.uniks.pmws2425.yahtzee.model.Dice;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CalculateStraightsTest {
    // the gameService will be unseeded here, for this test it will be only some methods from the gameService required
    GameService gameService = new GameService(false);
    List<Dice> diceList = gameService.getDices();

    @Test
    public void calculateSmallStraightTest() {
        // Here it will be tested, if a small straight will be recognized, if yes, then the method should return 30 points
        // if not, the method should return zero points

        diceList.getFirst().setNumber(6);
        diceList.get(1).setNumber(3);
        diceList.get(2).setNumber(5);
        diceList.get(3).setNumber(5);
        diceList.get(4).setNumber(4);
        int result = gameService.calculateStraights(4);
        Assertions.assertEquals(30, result);

        diceList.getFirst().setNumber(1);
        diceList.get(1).setNumber(1);
        diceList.get(2).setNumber(3);
        diceList.get(3).setNumber(2);
        diceList.get(4).setNumber(4);
        result = gameService.calculateStraights(4);
        Assertions.assertEquals(30, result);

        // here it should be 0, because it doesn't exist a small straight
        diceList.getFirst().setNumber(1);
        diceList.get(1).setNumber(1);
        diceList.get(2).setNumber(3);
        diceList.get(3).setNumber(1);
        diceList.get(4).setNumber(4);
        result = gameService.calculateStraights(4);
        Assertions.assertEquals(0, result);
    }


    @Test
    public void calculateBigStraightTest() {
        // Here it will be tested, if a big straight will be recognized, if yes, then the method should return 40 points
        // if not, the method should return zero points

        diceList.getFirst().setNumber(6);
        diceList.get(1).setNumber(3);
        diceList.get(2).setNumber(5);
        diceList.get(3).setNumber(2);
        diceList.get(4).setNumber(4);
        int result = gameService.calculateStraights(5);
        Assertions.assertEquals(40, result);

        diceList.getFirst().setNumber(1);
        diceList.get(1).setNumber(5);
        diceList.get(2).setNumber(3);
        diceList.get(3).setNumber(2);
        diceList.get(4).setNumber(4);
        result = gameService.calculateStraights(5);
        Assertions.assertEquals(40, result);

        // here it should be 0, because it doesn't exist a small straight
        diceList.getFirst().setNumber(1);
        diceList.get(1).setNumber(1);
        diceList.get(2).setNumber(3);
        diceList.get(3).setNumber(1);
        diceList.get(4).setNumber(6);
        result = gameService.calculateStraights(5);
        Assertions.assertEquals(0, result);

    }

    @Test
    public void calculateSmallAndBigStraightTest() {
        // Here it will be tested, if a big and a small straight will be recognized, if yes, then the method should return 30 and 40 points
        // if not, the method should return zero points for both

        diceList.getFirst().setNumber(6);
        diceList.get(1).setNumber(3);
        diceList.get(2).setNumber(5);
        diceList.get(3).setNumber(2);
        diceList.get(4).setNumber(4);
        int smallStraightResult = gameService.calculateStraights(4);
        int bigStraightResult = gameService.calculateStraights(5);
        Assertions.assertEquals(40, bigStraightResult);
        Assertions.assertEquals(30, smallStraightResult);

        diceList.getFirst().setNumber(1);
        diceList.get(1).setNumber(5);
        diceList.get(2).setNumber(3);
        diceList.get(3).setNumber(2);
        diceList.get(4).setNumber(4);
        bigStraightResult = gameService.calculateStraights(5);
        smallStraightResult = gameService.calculateStraights(4);
        Assertions.assertEquals(40, bigStraightResult);
        Assertions.assertEquals(30, smallStraightResult);

        // here it should be 0, because it doesn't exist a small straight
        diceList.getFirst().setNumber(1);
        diceList.get(1).setNumber(1);
        diceList.get(2).setNumber(1);
        diceList.get(3).setNumber(1);
        diceList.get(4).setNumber(6);
        bigStraightResult = gameService.calculateStraights(5);
        smallStraightResult = gameService.calculateStraights(4);
        Assertions.assertEquals(bigStraightResult, smallStraightResult);
        Assertions.assertEquals(0, smallStraightResult);
        Assertions.assertEquals(0, bigStraightResult);

    }
}
