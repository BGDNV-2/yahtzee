package de.uniks.pmws2425.yahtzee.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Collections;
import java.util.Collection;
import java.beans.PropertyChangeSupport;

public class Player {
    public static final String PROPERTY_NAME = "name";
    public static final String PROPERTY_POINTS = "points";
    public static final String PROPERTY_CAN_PLAY = "canPlay";
    public static final String PROPERTY_ROLLS_COUNT = "rollsCount";
    public static final String PROPERTY_SELECTED_FIELD = "selectedField";
    public static final String PROPERTY_PLAYED_FIELDS = "playedFields";
    public static final String PROPERTY_DICES = "dices";
    public static final String PROPERTY_GAME = "game";
    public static final String PROPERTY_OPPONENTS = "opponents";
    public static final String PROPERTY_TOTAL = "total";
    public static final String PROPERTY_UPPER_PART = "upperPart";
    public static final String PROPERTY_LOWER_PART = "lowerPart";
    public static final String PROPERTY_BONUS = "bonus";
    public static final String PROPERTY_YAHTZEE_BONUS = "yahtzeeBonus";
    public static final String PROPERTY_WINS = "wins";
    public static final String PROPERTY_LOSSES = "losses";
    public static final String PROPERTY_BEST_SCORE = "bestScore";

    private String name;

    @JsonIgnore
    private int points;

    @JsonIgnore
    private boolean canPlay;

    @JsonIgnore
    private int rollsCount;

    @JsonIgnore
    private String selectedField;

    @JsonIgnore
    private List<String> playedFields;

    @JsonIgnore
    private List<Dice> dices;

    @JsonIgnore
    private Game game;

    @JsonIgnore
    private List<Player> opponents;

    protected PropertyChangeSupport listeners;

    @JsonIgnore
    private int total;

    @JsonIgnore
    private int upperPart;

    @JsonIgnore
    private int lowerPart;

    @JsonIgnore
    private int bonus;

    @JsonIgnore
    private int yahtzeeBonus;

    private int wins;
    private int losses;
    private int bestScore;

    public String getName() {
        return this.name;
    }

    public Player setName(String value) {
        if (Objects.equals(value, this.name)) {
            return this;
        }

        final String oldValue = this.name;
        this.name = value;
        this.firePropertyChange(PROPERTY_NAME, oldValue, value);
        return this;
    }

    public int getPoints() {
        return this.points;
    }

    public Player setPoints(int value) {
        if (value == this.points) {
            return this;
        }

        final int oldValue = this.points;
        this.points = value;
        this.firePropertyChange(PROPERTY_POINTS, oldValue, value);
        return this;
    }

    public boolean isCanPlay() {
        return this.canPlay;
    }

    public Player setCanPlay(boolean value) {
        if (value == this.canPlay) {
            return this;
        }

        final boolean oldValue = this.canPlay;
        this.canPlay = value;
        this.firePropertyChange(PROPERTY_CAN_PLAY, oldValue, value);
        return this;
    }

    public int getRollsCount() {
        return this.rollsCount;
    }

    public Player setRollsCount(int value) {
        if (value == this.rollsCount) {
            return this;
        }

        final int oldValue = this.rollsCount;
        this.rollsCount = value;
        this.firePropertyChange(PROPERTY_ROLLS_COUNT, oldValue, value);
        return this;
    }

    public String getSelectedField() {
        return this.selectedField;
    }

    public Player setSelectedField(String value) {
        if (Objects.equals(value, this.selectedField)) {
            return this;
        }

        final String oldValue = this.selectedField;
        this.selectedField = value;
        this.firePropertyChange(PROPERTY_SELECTED_FIELD, oldValue, value);
        return this;
    }

    public List<String> getPlayedFields() {
        return this.playedFields != null ? Collections.unmodifiableList(this.playedFields) : Collections.emptyList();
    }

    public Player withPlayedFields(String value) {
        if (this.playedFields == null) {
            this.playedFields = new ArrayList<>();
        }
        if (this.playedFields.add(value)) {
            this.firePropertyChange(PROPERTY_PLAYED_FIELDS, null, value);
        }
        return this;
    }

    public Player withPlayedFields(String... value) {
        for (final String item : value) {
            this.withPlayedFields(item);
        }
        return this;
    }

    public Player withPlayedFields(Collection<? extends String> value) {
        for (final String item : value) {
            this.withPlayedFields(item);
        }
        return this;
    }

    public Player withoutPlayedFields(String value) {
        if (this.playedFields != null && this.playedFields.removeAll(Collections.singleton(value))) {
            this.firePropertyChange(PROPERTY_PLAYED_FIELDS, value, null);
        }
        return this;
    }

    public Player withoutPlayedFields(String... value) {
        for (final String item : value) {
            this.withoutPlayedFields(item);
        }
        return this;
    }

    public Player withoutPlayedFields(Collection<? extends String> value) {
        for (final String item : value) {
            this.withoutPlayedFields(item);
        }
        return this;
    }

    public List<Dice> getDices() {
        return this.dices != null ? Collections.unmodifiableList(this.dices) : Collections.emptyList();
    }

    public Player withDices(Dice value) {
        if (this.dices == null) {
            this.dices = new ArrayList<>();
        }
        if (!this.dices.contains(value)) {
            this.dices.add(value);
            value.setPlayer(this);
            this.firePropertyChange(PROPERTY_DICES, null, value);
        }
        return this;
    }

    public Player withDices(Dice... value) {
        for (final Dice item : value) {
            this.withDices(item);
        }
        return this;
    }

    public Player withDices(Collection<? extends Dice> value) {
        for (final Dice item : value) {
            this.withDices(item);
        }
        return this;
    }

    public Player withoutDices(Dice value) {
        if (this.dices != null && this.dices.remove(value)) {
            value.setPlayer(null);
            this.firePropertyChange(PROPERTY_DICES, value, null);
        }
        return this;
    }

    public Player withoutDices(Dice... value) {
        for (final Dice item : value) {
            this.withoutDices(item);
        }
        return this;
    }

    public Player withoutDices(Collection<? extends Dice> value) {
        for (final Dice item : value) {
            this.withoutDices(item);
        }
        return this;
    }

    public Game getGame() {
        return this.game;
    }

    public Player setGame(Game value) {
        if (this.game == value) {
            return this;
        }

        final Game oldValue = this.game;
        if (this.game != null) {
            this.game = null;
            oldValue.withoutPlayers(this);
        }
        this.game = value;
        if (value != null) {
            value.withPlayers(this);
        }
        this.firePropertyChange(PROPERTY_GAME, oldValue, value);
        return this;
    }

    public List<Player> getOpponents() {
        return this.opponents != null ? Collections.unmodifiableList(this.opponents) : Collections.emptyList();
    }

    public Player withOpponents(Player value) {
        if (this.opponents == null) {
            this.opponents = new ArrayList<>();
        }
        if (!this.opponents.contains(value)) {
            this.opponents.add(value);
            value.withOpponents(this);
            this.firePropertyChange(PROPERTY_OPPONENTS, null, value);
        }
        return this;
    }

    public Player withOpponents(Player... value) {
        for (final Player item : value) {
            this.withOpponents(item);
        }
        return this;
    }

    public Player withOpponents(Collection<? extends Player> value) {
        for (final Player item : value) {
            this.withOpponents(item);
        }
        return this;
    }

    public Player withoutOpponents(Player value) {
        if (this.opponents != null && this.opponents.remove(value)) {
            value.withoutOpponents(this);
            this.firePropertyChange(PROPERTY_OPPONENTS, value, null);
        }
        return this;
    }

    public Player withoutOpponents(Player... value) {
        for (final Player item : value) {
            this.withoutOpponents(item);
        }
        return this;
    }

    public Player withoutOpponents(Collection<? extends Player> value) {
        for (final Player item : value) {
            this.withoutOpponents(item);
        }
        return this;
    }

    public int getTotal() {
        return this.total;
    }

    public Player setTotal(int value) {
        if (value == this.total) {
            return this;
        }

        final int oldValue = this.total;
        this.total = value;
        this.firePropertyChange(PROPERTY_TOTAL, oldValue, value);
        return this;
    }

    public int getUpperPart() {
        return this.upperPart;
    }

    public Player setUpperPart(int value) {
        if (value == this.upperPart) {
            return this;
        }

        final int oldValue = this.upperPart;
        this.upperPart = value;
        this.firePropertyChange(PROPERTY_UPPER_PART, oldValue, value);
        return this;
    }

    public int getLowerPart() {
        return this.lowerPart;
    }

    public Player setLowerPart(int value) {
        if (value == this.lowerPart) {
            return this;
        }

        final int oldValue = this.lowerPart;
        this.lowerPart = value;
        this.firePropertyChange(PROPERTY_LOWER_PART, oldValue, value);
        return this;
    }

    public int getBonus() {
        return this.bonus;
    }

    public Player setBonus(int value) {
        if (value == this.bonus) {
            return this;
        }

        final int oldValue = this.bonus;
        this.bonus = value;
        this.firePropertyChange(PROPERTY_BONUS, oldValue, value);
        return this;
    }

    public int getYahtzeeBonus() {
        return this.yahtzeeBonus;
    }

    public Player setYahtzeeBonus(int value) {
        if (value == this.yahtzeeBonus) {
            return this;
        }

        final int oldValue = this.yahtzeeBonus;
        this.yahtzeeBonus = value;
        this.firePropertyChange(PROPERTY_YAHTZEE_BONUS, oldValue, value);
        return this;
    }

    public int getWins() {
        return this.wins;
    }

    public Player setWins(int value) {
        if (value == this.wins) {
            return this;
        }

        final int oldValue = this.wins;
        this.wins = value;
        this.firePropertyChange(PROPERTY_WINS, oldValue, value);
        return this;
    }

    public int getLosses() {
        return this.losses;
    }

    public Player setLosses(int value) {
        if (value == this.losses) {
            return this;
        }

        final int oldValue = this.losses;
        this.losses = value;
        this.firePropertyChange(PROPERTY_LOSSES, oldValue, value);
        return this;
    }

    public int getBestScore() {
        return this.bestScore;
    }

    public Player setBestScore(int value) {
        if (value == this.bestScore) {
            return this;
        }

        final int oldValue = this.bestScore;
        this.bestScore = value;
        this.firePropertyChange(PROPERTY_BEST_SCORE, oldValue, value);
        return this;
    }

    public boolean firePropertyChange(String propertyName, Object oldValue, Object newValue) {
        if (this.listeners != null) {
            this.listeners.firePropertyChange(propertyName, oldValue, newValue);
            return true;
        }
        return false;
    }

    public PropertyChangeSupport listeners() {
        if (this.listeners == null) {
            this.listeners = new PropertyChangeSupport(this);
        }
        return this.listeners;
    }

    @Override
    public String toString() {
        final StringBuilder result = new StringBuilder();
        result.append(' ').append(this.getName());
        result.append(' ').append(this.getSelectedField());
        result.append(' ').append(this.getPlayedFields());
        return result.substring(1);
    }

    public void removeYou() {
        this.withoutDices(new ArrayList<>(this.getDices()));
        this.setGame(null);
        this.withoutOpponents(new ArrayList<>(this.getOpponents()));
    }
}
