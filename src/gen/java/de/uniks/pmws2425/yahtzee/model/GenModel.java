package de.uniks.pmws2425.yahtzee.model;

import org.fulib.builder.ClassModelDecorator;
import org.fulib.builder.ClassModelManager;
import org.fulib.builder.reflect.Link;

import java.util.List;

public class GenModel implements ClassModelDecorator {

    class Game {
        private String name;
        private Player winner;

        @Link("game")
        private List<Player> players;
    }

    class Player {
        private String name;
        private int points;
        private boolean canPlay;
        private int rollsCount;
        private String selectedField;
        private List<String> playedFields;

        // These fields were not in the modelling part
        private int total;
        private int upperPart;
        private int lowerPart;
        private int bonus;
        private int yahtzeeBonus;
        private int wins;
        private int losses;
        private int bestScore;

        @Link("players")
        private Game game;

        @Link("opponents")
        private List<Player> opponents;

        @Link("player")
        private List<Dice> dices;
    }

    class Dice {
        private int number;
        private boolean isSelected;

        @Link("dices")
        private Player player;
    }


    @Override
    public void decorate(ClassModelManager mm) {
        mm.haveNestedClasses(GenModel.class);
    }
}
