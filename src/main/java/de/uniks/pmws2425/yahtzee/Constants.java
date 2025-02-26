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

    private static final String DATA_FOLDER_NAME = "data";


    // GETTER METHODS
    // GETTER FOR NUMBERS

    public static long getSeed() {
        return SEED;
    }

    public static int getNumberOfDices() {
        return NUMBER_DICES;
    }

    public static int getFullHouse() { return FULL_HOUSE; }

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

    public static int getBonusThreshold() { return BONUS_THRESHOLD; }

    public static int getZero() {
        return ZERO;
    }

    public static int getMaxRollCount() {
        return MAX_ROLL_COUNT;
    }

    public static int getMinPlayerCount() { return MIN_PLAYER_COUNT; }

    public static int getYahtzeeBonus() { return YAHTZEE_BONUS; }

    // GETTER FOR FIELDS

    public static String getOnesField() { return ONES; }

    public static String getTwosField() { return TWOS; }

    public static String getThreesField() { return THREES; }

    public static String getFoursField() { return FOURS; }

    public static String getFivesField() { return FIVES; }

    public static String getSixesField() { return SIXES; }

    public static String getThreeKindField() { return THREE_KIND; }

    public static String getFourKindField() { return FOUR_KIND; }

    public static String getFullHouseField() { return FH; }

    public static String getSmallStraightField() { return SM_STRAIGHT; }

    public static String getBigStraightField() { return BG_STRAIGHT; }

    public static String getYahtzeeField() { return YAHTZEE_FIELD; }

    public static String getChanceField() { return CHANCE_FIELD; }

    public static String getNextPlayer() { return NEXT_PLAYER; }

    public static String getRoll() { return ROLL; }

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
    public static String getDataFolderName() { return DATA_FOLDER_NAME; }

}


