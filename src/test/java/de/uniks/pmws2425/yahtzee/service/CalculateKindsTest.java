package de.uniks.pmws2425.yahtzee.service;

import de.uniks.pmws2425.yahtzee.model.Dice;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CalculateKindsTest {
    GameService gameService = new GameService(false);
    List<Dice> diceList = gameService.getDices();


    // for the dices - it will be a simulated "roll" - the dice numbers will be set manually

    @Test
    public void calculateFourOfAKindTest() {
        // Proofing the method if it recognizes a four of a kind, and it returns the sum of all dices
        // if not, than the value of the function should be zero

        diceList.getFirst().setNumber(5);
        diceList.get(1).setNumber(5);
        diceList.get(2).setNumber(5);
        diceList.get(3).setNumber(1);
        diceList.get(4).setNumber(5);
        int result = gameService.calculateKinds(4);
        Assertions.assertEquals(21, result);


        diceList.getFirst().setNumber(5);
        diceList.get(1).setNumber(5);
        diceList.get(2).setNumber(1);
        diceList.get(3).setNumber(1);
        diceList.get(4).setNumber(3);
        result = gameService.calculateKinds(4);
        Assertions.assertEquals(0, result);
    }

    @Test
    public void calculateThreeOfAKindTest() {
        diceList.getFirst().setNumber(2);
        diceList.get(1).setNumber(2);
        diceList.get(2).setNumber(6);
        diceList.get(3).setNumber(6);
        diceList.get(4).setNumber(6);
        int result = gameService.calculateKinds(3);
        Assertions.assertEquals(22, result);

        diceList.getFirst().setNumber(6);
        diceList.get(1).setNumber(5);
        diceList.get(2).setNumber(1);
        diceList.get(3).setNumber(1);
        diceList.get(4).setNumber(3);
        result = gameService.calculateKinds(4);
        Assertions.assertEquals(0, result);


    }

    @Test
    public void calculateThreeAndFourOfAKindTest() {
        // No three nor four of a kind should be here, so the results should be zero
        diceList.getFirst().setNumber(1);
        diceList.get(1).setNumber(4);
        diceList.get(2).setNumber(5);
        diceList.get(3).setNumber(6);
        diceList.get(4).setNumber(6);

        int threeKindResult = gameService.calculateKinds(3);
        int fourKindResult = gameService.calculateKinds(4);
        Assertions.assertEquals(0, threeKindResult);
        Assertions.assertEquals(0, fourKindResult);

        // Now should exist both three and four of a kind. The method calculateKinds should return the same value for both kinds
        diceList.getFirst().setNumber(3);
        diceList.get(1).setNumber(4);
        diceList.get(2).setNumber(4);
        diceList.get(3).setNumber(4);
        diceList.get(4).setNumber(4);
        threeKindResult = gameService.calculateKinds(3);
        fourKindResult = gameService.calculateKinds(4);
        Assertions.assertEquals(fourKindResult, threeKindResult);
        Assertions.assertEquals(19, threeKindResult);
        Assertions.assertEquals(19, fourKindResult);
    }


}
