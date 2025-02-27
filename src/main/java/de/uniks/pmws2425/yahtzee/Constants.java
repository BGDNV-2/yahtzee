package de.uniks.pmws2425.yahtzee;

import java.util.ArrayList;
import java.util.List;

public class Constants {

    private static final long SEED = 69420L;
    private static final int NUMBER_DICES = 5;
    private static final int FULL_HOUSE = 25;
    private static final int SMALL_STRAIGHT = 30;
    private static final int BIG_STRAIGHT = 40;
    private static final int YAHTZEE = 50;
    private static final int BONUS = 35;
    private static final int BONUS_THRESHOLD = 63;
    private static final int ZERO = 0;
    private static final int MAX_ROLL_COUNT = 3;
    private static final int MIN_PLAYER_COUNT = 2;
    private static final int YAHTZEE_BONUS = 100;

    // FIELDS
    private static final String ONES = "ones";
    private static final String TWOS = "twos";
    private static final String THREES = "threes";
    private static final String FOURS = "fours";
    private static final String FIVES = "fives";
    private static final String SIXES = "sixes";

    private static final String THREE_KIND = "three kind";
    private static final String FOUR_KIND = "four kind";
    private static final String FH = "full house";
    private static final String SM_STRAIGHT = "small straight";
    private static final String BG_STRAIGHT = "big straight";
    private static final String YAHTZEE_FIELD = "yahtzee";
    private static final String CHANCE_FIELD = "chance";

    private static final String NEXT_PLAYER = "Next Player";
    private static final String ROLL = "ROLL";

    // OTHER CONSTANTS
    private static final String DATA_FOLDER_NAME = "data";
    private static final int ONE = 1;
    private static final int TWO = 2;
    private static final int THREE = 3;
    private static final int FOUR = 4;
    private static final int FIVE = 5;
    private static final int SIX = 6;
    private static final int DUMMY_DICE = 7;
    private static final String WINNER = "WINNER: ";
    private static final String DRAW = "DRAW";


    // QUERIES
    private static final String ONE_PANE = "#onePane";
    private static final String TWO_PANE = "#twoPane";
    private static final String THREE_PANE = "#threePane";
    private static final String FOUR_PANE = "#fourPane";
    private static final String FIVE_PANE = "#fivePane";
    private static final String SIX_PANE = "#sixPane";
    private static final String THREE_KIND_PANE = "#threeKindPane";
    private static final String FOUR_KIND_PANE = "#fourKindPane";
    private static final String FULL_HOUSE_PANE = "#fullHousePane";
    private static final String SMALL_STRAIGHT_PANE = "#smallPane";
    private static final String BIG_STRAIGHT_PANE = "#bigPane";
    private static final String YAHTZEE_PANE = "#yahtzeePane";
    private static final String CHANCE_PANE = "#chancePane";
    private static final String ROLL_BUTTON = "#rollButton";
    public static final String D1 = "#diceOneImageView";
    public static final String D2 = "#diceTwoImageView";
    public static final String D3 = "#diceThreeImageView";
    public static final String D4 = "#diceFourImageView";
    public static final String D5 = "#diceFiveImageView";


    // GETTER METHODS
    // GETTER FOR NUMBERS

    public static long getSeed() {
        return SEED;
    }

    public static int getNumberOfDices() {
        return NUMBER_DICES;
    }

    public static int getFullHouse() {
        return FULL_HOUSE;
    }

    public static int getSmallStraight() {
        return SMALL_STRAIGHT;
    }

    public static int getBigStraight() {
        return BIG_STRAIGHT;
    }

    public static int getYahtzee() {
        return YAHTZEE;
    }

    public static int getBonus() {
        return BONUS;
    }

    public static int getBonusThreshold() {
        return BONUS_THRESHOLD;
    }

    public static int getZero() {
        return ZERO;
    }

    public static int getMaxRollCount() {
        return MAX_ROLL_COUNT;
    }

    public static int getMinPlayerCount() {
        return MIN_PLAYER_COUNT;
    }

    public static int getYahtzeeBonus() {
        return YAHTZEE_BONUS;
    }

    // GETTER FOR FIELDS

    public static String getOnesField() {
        return ONES;
    }

    public static String getTwosField() {
        return TWOS;
    }

    public static String getThreesField() {
        return THREES;
    }

    public static String getFoursField() {
        return FOURS;
    }

    public static String getFivesField() {
        return FIVES;
    }

    public static String getSixesField() {
        return SIXES;
    }

    public static String getThreeKindField() {
        return THREE_KIND;
    }

    public static String getFourKindField() {
        return FOUR_KIND;
    }

    public static String getFullHouseField() {
        return FH;
    }

    public static String getSmallStraightField() {
        return SM_STRAIGHT;
    }

    public static String getBigStraightField() {
        return BG_STRAIGHT;
    }

    public static String getYahtzeeField() {
        return YAHTZEE_FIELD;
    }

    public static String getChanceField() {
        return CHANCE_FIELD;
    }

    public static String getNextPlayer() {
        return NEXT_PLAYER;
    }

    public static String getRoll() {
        return ROLL;
    }

    public static List<String> getAllFields() {
        List<String> fields = new ArrayList<>();
        fields.add(ONES);
        fields.add(TWOS);
        fields.add(THREES);
        fields.add(FOURS);
        fields.add(FIVES);
        fields.add(SIXES);
        fields.add(THREE_KIND);
        fields.add(FOUR_KIND);
        fields.add(FH);
        fields.add(SM_STRAIGHT);
        fields.add(BG_STRAIGHT);
        fields.add(YAHTZEE_FIELD);
        fields.add(CHANCE_FIELD);
        return fields;
    }

    // OTHER
    public static String getDataFolderName() {
        return DATA_FOLDER_NAME;
    }

    public static int getOne() {
        return ONE;
    }

    public static int getTwo() {
        return TWO;
    }

    public static int getThree() {
        return THREE;
    }

    public static int getFour() {
        return FOUR;
    }

    public static int getFive() {
        return FIVE;
    }

    public static int getSix() {
        return SIX;
    }

    public static int getDummyDice() {
        return DUMMY_DICE;
    }

    public static String getWinner() {
        return WINNER;
    }

    public static String getDraw() {
        return DRAW;
    }


    public static String getOnePane() {
        return ONE_PANE;
    }

    public static String getTwoPane() {
        return TWO_PANE;
    }

    public static String getThreePane() {
        return THREE_PANE;
    }

    public static String getFourPane() {
        return FOUR_PANE;
    }

    public static String getFivePane() {
        return FIVE_PANE;
    }

    public static String getSixPane() {
        return SIX_PANE;
    }

    public static String getThreeKindPane() {
        return THREE_KIND_PANE;
    }

    public static String getFourKindPane() {
        return FOUR_KIND_PANE;
    }

    public static String getFullHousePane() {
        return FULL_HOUSE_PANE;
    }

    public static String getSmallStraightPane() {
        return SMALL_STRAIGHT_PANE;
    }

    public static String getBigStraightPane() {
        return BIG_STRAIGHT_PANE;
    }

    public static String getYahtzeePane() {
        return YAHTZEE_PANE;
    }

    public static String getChancePane() {
        return CHANCE_PANE;
    }

    public static String getRollButton() {
        return ROLL_BUTTON;
    }
}


