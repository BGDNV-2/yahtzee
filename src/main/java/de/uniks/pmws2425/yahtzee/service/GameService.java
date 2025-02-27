package de.uniks.pmws2425.yahtzee.service;


import de.uniks.pmws2425.yahtzee.Constants;
import de.uniks.pmws2425.yahtzee.model.Dice;
import de.uniks.pmws2425.yahtzee.model.Game;
import de.uniks.pmws2425.yahtzee.model.Player;

import java.util.*;

public class GameService {

    // Important for testing it should be true, if playing, it should be false
    private boolean isSeeded = true;
    private List<Dice> dices = new ArrayList<>();
    private List<Player> players = new ArrayList<>();
    private final List<String> allFields = Constants.getAllFields();
    private final Random randomGenerator = setSeed(isSeeded);

    private Player player;
    private Game game;

    public GameService(boolean isSeeded) {
        this.isSeeded = isSeeded;
        this.dices = setDices(Constants.getNumberOfDices());
        this.game = new Game();
    }


    public void roll() {
        int rollCount = player.getRollsCount();

        if (rollCount >= Constants.getMaxRollCount()) {
            this.player.setCanPlay(false);
            int currentPlayerIndex = players.indexOf(this.player);
            int nextPlayerIndex = (currentPlayerIndex + 1) % players.size();
            this.player = players.get(nextPlayerIndex);
            this.player.setCanPlay(true);
            return;
        }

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

        if (isStraight && straightCount == Constants.getFour()) {
            return Constants.getSmallStraight();
        } else if (isStraight && straightCount == Constants.getFive()) {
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

        for (int i = 0; i < dices.size() - 1; i++) {
            if (dices.get(i).getNumber() != dices.get(i + 1).getNumber()) {
                return Constants.getZero();
            }
        }

        if (!player.getPlayedFields().contains(Constants.getYahtzeeField())) {
            player.setYahtzeeBonus(Constants.getYahtzee());
            return Constants.getYahtzee();
        } else {
            if (player.getYahtzeeBonus() == Constants.getYahtzee()) {
                player.setYahtzeeBonus(Constants.getYahtzeeBonus());
                return Constants.getYahtzeeBonus() + Constants.getYahtzee();
            }
            return Constants.getZero();
        }
    }

    public int calculateTotal(int number) {
        int total = calculateOnlyNumbers(number);
        player.setTotal(player.getTotal() + total);
        return total;
    }

    public int calculateBonus() {
        if (player.getTotal() >= Constants.getBonusThreshold() && player.getBonus() == 0) {
            player.setBonus(Constants.getBonus());
        }
        return player.getBonus();
    }

    public int calculateUpperPart() {
        calculateBonus();
        int upperPart = player.getTotal() + player.getBonus();
        player.setUpperPart(upperPart);

        player.setPoints(upperPart + player.getLowerPart());

        return upperPart;
    }

    public int calculateLowerPart(int number) {
        int lowerPart = player.getLowerPart() + number;
        player.setLowerPart(lowerPart);
        player.setPoints(player.getUpperPart() + player.getLowerPart());
        return lowerPart;
    }

    public List<Player> checkWinner() {
        boolean done = true;
        for (Player player : this.players) {
            if (player.getPlayedFields().size() < allFields.size()) {
                done = false;
                break;
            }
        }

        if (!done) {
            return null;
        }

        List<Player> scoreBoardPlayers = new ArrayList<>();
        scoreBoardPlayers.addAll(players);

        if (game.getWinner() != null) {
            return scoreBoardPlayers;
        }

        if (scoreBoardPlayers.size() == players.size()) {
            for (int i = 0; i < scoreBoardPlayers.size() - 1; i++) {
                for (int j = 0; j < scoreBoardPlayers.size() - i - 1; j++) {
                    if (scoreBoardPlayers.get(j).getPoints() < scoreBoardPlayers.get(j + 1).getPoints()) {
                        Player tempPlayer = scoreBoardPlayers.get(j);
                        scoreBoardPlayers.set(j, scoreBoardPlayers.get(j + 1));
                        scoreBoardPlayers.set(j + 1, tempPlayer);
                    }
                }
            }

            if (scoreBoardPlayers.get(0).getPoints() == scoreBoardPlayers.get(1).getPoints()) {

                for (Player player : scoreBoardPlayers) {
                    if (player.getPoints() > player.getBestScore()) {
                        player.setBestScore(player.getPoints());
                    }
                }

                game.setWinner(null);
                game.setName(null);
                return scoreBoardPlayers;
            }

            game.setWinner(scoreBoardPlayers.getFirst());
            game.getWinner().setBestScore(scoreBoardPlayers.getFirst().getPoints());
            game.setName(null);
            winnerLoser();
            return scoreBoardPlayers;
        }
        return null;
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

        List<Dice> sortedDices = new ArrayList<>(dices);

        // Bubble Sort
        for (int i = 0; i < sortedDices.size() - 1; i++) {
            for (int j = 0; j < sortedDices.size() - i - 1; j++) {
                if (sortedDices.get(j).getNumber() > sortedDices.get(j + 1).getNumber()) {
                    Dice tempDice = sortedDices.get(j);
                    sortedDices.set(j, sortedDices.get(j + 1));
                    sortedDices.set(j + 1, tempDice);
                }
            }
        }
        return sortedDices;
    }

    public void winnerLoser() {
        Player winner = game.getWinner();
        if (winner == null) {
            return;
        }
        for (Player player : players) {
            if (player == winner && game.getName() == null) {
                player.setWins(player.getWins() + 1);
            } else {
                player.setLosses(player.getLosses() + 1);
            }
            if (player.getPoints() > player.getBestScore()) {
                player.setBestScore(player.getPoints());
            }
        }
    }
}
