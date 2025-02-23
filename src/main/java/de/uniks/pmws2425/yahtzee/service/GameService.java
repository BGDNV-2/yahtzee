package de.uniks.pmws2425.yahtzee.service;


import de.uniks.pmws2425.yahtzee.Constants;
import de.uniks.pmws2425.yahtzee.model.Dice;
import de.uniks.pmws2425.yahtzee.model.Game;
import de.uniks.pmws2425.yahtzee.model.Player;

import java.util.*;

public class GameService {

    private final boolean isSeeded;
    private List<Dice> dices = new ArrayList<>();
    private List<Player> players = new ArrayList<>();
    private final List<String> allFields = Constants.getAllFields();

    private Player player;
    private Game game;

    public GameService(boolean isSeeded) {
        this.isSeeded = isSeeded;
        this.dices = setDices(Constants.getNumberOfDices());
        this.game = new Game();
    }


    public void roll(boolean isSeeded) {
        int rollCount = player.getRollsCount();


        if (rollCount >= Constants.getMaxRollCount()) {
            this.player.setCanPlay(false);
            int currentPlayerIndex = players.indexOf(this.player);
            int nextPlayerIndex = (currentPlayerIndex + 1) % players.size();
            this.player = players.get(nextPlayerIndex);
            this.player.setCanPlay(true);
            return;
        }


        Random randomGenerator = setSeed(isSeeded);

        for (int i = 0; i < dices.size(); i++) {
            int randomNumber = randomGenerator.nextInt(1, 7);
            if (!dices.get(i).isIsSelected()) {
                dices.get(i).setNumber(randomNumber);
            }
        }
        rollCount++;
        player.setRollsCount(rollCount);
    }

    public int calculateOnlyNumbers(int number) {
        int result = 0;

        for (int i = 0; i < dices.size(); i++) {
            int candidate = dices.get(i).getNumber();

            if (candidate == number) {
                result += candidate;
            }
        }
        return result;
    }

    public int calculateKinds(int number) {
        List<Dice> sortedDices = getSortedDiceNumbers(dices);
        boolean isKind = false;
        int sameNumberCount = 1;

        for (int i = 0; i < sortedDices.size() - 1; i++) {
            if ((sortedDices.get(i).getNumber()) == (sortedDices.get(i + 1).getNumber())) {
                sameNumberCount++;

                if (sameNumberCount >= number) {
                    isKind = true;
                    break;
                }
            } else {
                sameNumberCount = 1;
            }
        }

        if (isKind) {
            return calculateChance();
        } else {
            return Constants.getZero();
        }
    }

    public int calculateFullHouse() {
        List<Dice> sortedDices = getSortedDiceNumbers(dices);

        if (!(sortedDices.getFirst().getNumber() == sortedDices.get(1).getNumber())) {
            return Constants.getZero();
        }

        if (!(sortedDices.getLast().getNumber() == sortedDices.get(3).getNumber())) {
            return Constants.getZero();
        }

        // Case x,x,x,y,y
        if (sortedDices.get(1).getNumber() == sortedDices.get(2).getNumber()) {
            if (!(sortedDices.get(2).getNumber() == sortedDices.get(3).getNumber())) {
                return Constants.getFullHouse();
            }
        }

        // Case x,x,y,y,y
        if (sortedDices.get(2).getNumber() == sortedDices.get(3).getNumber()) {
            if (!(sortedDices.get(1).getNumber() == sortedDices.get(2).getNumber())) {
                return Constants.getFullHouse();
            }
        }
        return Constants.getZero();
    }

    public int calculateStraights(int number) {
        List<Dice> sortedDices = getSortedDiceNumbers(dices);
        boolean isStraight = false;
        int straightCount = 1;

        for (int i = 0; i < dices.size() - 1; i++) {


            if (sortedDices.get(i).getNumber() == sortedDices.get(i + 1).getNumber() - 1) {
                straightCount++;

                if (straightCount >= number) {
                    isStraight = true;
                    break;
                }
            } else if (sortedDices.get(i).getNumber() == sortedDices.get(i + 1).getNumber()) {
                straightCount += 0;
            } else {
                straightCount = 1;
            }
        }

        if (isStraight && straightCount == 4) {
            return Constants.getSmallStraight();
        } else if (isStraight && straightCount == 5) {
            return Constants.getBigStraight();
        } else {
            return Constants.getZero();
        }
    }


    public int calculateChance() {
        int result = 0;
        for (int i = 0; i < dices.size(); i++) {
            result += dices.get(i).getNumber();
        }
        return result;
    }

    public int calculateYahtzee() {

        boolean candidate = false;

        for (int i = 0; i < dices.size() - 1; i++) {
            if (dices.get(i).getNumber() != dices.get(i + 1).getNumber()) {
                return Constants.getZero();
            }
            candidate = true;
        }

        if (candidate) {
            return Constants.getYahtzee();
        }
        return Constants.getZero();
    }

    public int calculateScore(int number) {
        int score = player.getPoints();
        score += number;
        player.setPoints(score);
        return score;
    }

    public int calculateTotal(int number) {
        int total = player.getTotal();
        total += calculateOnlyNumbers(number);
        if (total >= Constants.getBonusThreshold()) {
            player.setBonus(Constants.getBonus());
        }
        player.setTotal(total);
        player.setUpperPart(total + player.getBonus());
        return total;
    }

    public int calculateBonus() {
        int total = player.getTotal();

        if (total >= Constants.getBonusThreshold()) {
            player.setBonus(Constants.getBonus());
            return Constants.getBonus();
        }
        return Constants.getZero();
    }

    public int calculateUpperPart() {
        int upperPart = player.getTotal() + player.getBonus();
        player.setUpperPart(upperPart);
        return upperPart;
    }

    public int calculateLowerPart() {
        int lowerPart = player.getPoints() - player.getTotal();
        player.setLowerPart(lowerPart);
        return lowerPart;
    }

    public void checkWinner() {
        if (this.player.getPlayedFields().containsAll(allFields)) {
            game.setWinner(this.player);
        }
    }


    // SETTER AND GETTER
    public Random setSeed(boolean isSeeded) {

        if (isSeeded) {
            return new Random(Constants.getSeed());
        }
        return new Random();
    }

    public List<Dice> setDices(int number) {
        dices.clear();
        for (int i = 0; i < number; i++) {
            dices.add(new Dice().setNumber(6));
        }
        return dices;
    }

    public List<Dice> getDices() {
        return dices;
    }


    public void setPlayers(List<Player> players) {
        this.players = players;

        if (!players.isEmpty()) {
            this.player = players.getFirst();
            this.player.setCanPlay(true);
        }
    }

    public List<Player> getPlayers() {
        return players;
    }


    public Player getCurrentPlayer() {
       return this.player;
    }

    public void setNextPlayer() {
        for (Dice dice : dices) {
            dice.setIsSelected(false);
        }
        int index = players.indexOf(this.player);
        int nextPlayer = (index + 1) % players.size();

        this.player.setCanPlay(false);
        this.player = players.get(nextPlayer);
        for (Dice dice : dices) {
            dice.setPlayer(this.player);
        }
        this.player.setCanPlay(true);
        this.player.setRollsCount(Constants.getZero());
    }

    public void setPlayedField(String playedField) {
        if ((playedField != null) && !(player.getPlayedFields().contains(playedField))) {
            player.withPlayedFields(playedField);
        }
    }

    public int getScore() {
        return this.player.getPoints();
    }

    public Game getGame() {
        return game;
    }


    // HELPER METHODS
    public List<Dice> getSortedDiceNumbers(List<Dice> dices) {
        // Bubble Sort
        for (int i = 0; i < dices.size() - 1; i++) {
            for (int j = 0; j < dices.size() - i - 1; j++) {
                if (dices.get(j).getNumber() > dices.get(j + 1).getNumber()) {
                    Dice tempDice = dices.get(j);
                    dices.set(j, dices.get(j + 1));
                    dices.set(j + 1, tempDice);
                }
            }
        }
        return dices;
    }

}
