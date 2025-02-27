package de.uniks.pmws2425.yahtzee.controller.subcontroller;

import de.uniks.pmws2425.yahtzee.App;
import de.uniks.pmws2425.yahtzee.Constants;
import de.uniks.pmws2425.yahtzee.controller.Controller;
import de.uniks.pmws2425.yahtzee.model.Dice;
import de.uniks.pmws2425.yahtzee.model.Game;
import de.uniks.pmws2425.yahtzee.model.Player;
import de.uniks.pmws2425.yahtzee.service.GameService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PlayerViewSubController implements Controller {

    private final App app;
    private final GameService gameService;
    private Game game;
    private final Player player;
    List<Player> players = new ArrayList<>();
    private Parent parent;
    private List<Dice> dices = new ArrayList<>();

    private PropertyChangeListener playerTurnPropertyChangeListener;
    private PropertyChangeListener deactivateOpponentFieldPropertyChangeListener;
    private PropertyChangeListener onesPropertyChangeListener;
    private PropertyChangeListener twosPropertyChangeListener;
    private PropertyChangeListener threesPropertyChangeListener;
    private PropertyChangeListener foursPropertyChangeListener;
    private PropertyChangeListener fivesPropertyChangeListener;
    private PropertyChangeListener sixesPropertyChangeListener;

    private PropertyChangeListener chancePropertyChangeListener;
    private PropertyChangeListener yahtzeePropertyChangeListener;
    private PropertyChangeListener threeKindPropertyChangeListener;
    private PropertyChangeListener fourKindPropertyChangeListener;
    private PropertyChangeListener smallStraightPropertyChangeListener;
    private PropertyChangeListener bigStraightPropertyChangeListener;
    private PropertyChangeListener fullHousePropertyChangeListener;

    private PropertyChangeListener scorePropertyChangeListener;
    private PropertyChangeListener bonusPropertyChangeListener;
    private PropertyChangeListener upperPartPropertyChangeListener;
    private PropertyChangeListener lowerPartPropertyChangeListener;
    private PropertyChangeListener yahtzeeBonusPropertyChangeListener;
    private PropertyChangeListener rollsCountPropertyChangeListener;

    @FXML
    public Label playerNameLabel;

    @FXML
    public Pane playerPane;

    @FXML
    public Label oneLabel;

    @FXML
    public Label twoLabel;

    @FXML
    public Label threeLabel;

    @FXML
    public Label fourLabel;

    @FXML
    public Label fiveLabel;

    @FXML
    public Label sixLabel;

    @FXML
    public Label chanceLabel;

    @FXML
    public Label yahtzeeLabel;

    @FXML
    public Label threeKindLabel;

    @FXML
    public Label fourKindLabel;

    @FXML
    public Label fullHouseLabel;

    @FXML
    public Label smallLabel;

    @FXML
    public Label bigLabel;

    @FXML
    public Pane onePane;

    @FXML
    public Pane twoPane;

    @FXML
    public Pane threePane;

    @FXML
    public Pane fourPane;

    @FXML
    public Pane fivePane;

    @FXML
    public Pane sixPane;

    @FXML
    public Pane threeKindPane;

    @FXML
    public Pane fourKindPane;

    @FXML
    public Pane fullHousePane;

    @FXML
    public Pane smallPane;

    @FXML
    public Pane bigPane;

    @FXML
    public Pane yahtzeePane;

    @FXML
    public Pane chancePane;

    @FXML
    public Label scoreLabel;

    @FXML
    public Label totalLabel;

    @FXML
    public Label bonusLabel;

    @FXML
    public Label upperLabel;

    @FXML
    public Label lowerLabel;

    @FXML
    public Label secondUpperLabel;


    public PlayerViewSubController(App app, Player player, GameService gameService) {
        this.app = app;
        this.player = player;
        this.players.add(player);
        this.gameService = gameService;
    }


    @Override
    public String getTitle() {
        return "";
    }

    @Override
    public void init() {
        dices = gameService.getDices();
        this.game = gameService.getGame();

        final FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/de/uniks/pmws2425/yahtzee/view/subview/PlayerSubView.fxml"));
        fxmlLoader.setController(this);
        try {
            parent = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        for (Player player : players) {
            playerNameLabel.setText(player.getName());
        }

        setPlayerColor(this.player);

        // PCLs
        setAllPropertyListeners();

    }

    @Override
    public Parent render() throws IOException {

        dices = gameService.getDices();

        if (gameService.getCurrentPlayer() == this.player && player.getRollsCount() == Constants.getZero()) {
            parent.setDisable(true);
        } else {
            parent.setDisable(false);
        }

        this.player.listeners().addPropertyChangeListener(Player.PROPERTY_YAHTZEE_BONUS, yahtzeeBonusPropertyChangeListener);

        onePane.setOnMouseClicked(event -> {
            if (gameService.getCurrentPlayer() != this.player) {
                return;
            }
            setClickedPane(onePane, oneLabel);
            removeDiceListener(onesPropertyChangeListener);
            if (!(player.getPlayedFields().contains(Constants.getOnesField()))) {
                calculateUpperPartAndSetTotal(Constants.getOne());
            }
            gameService.setPlayedField(Constants.getOnesField());
            parent.setDisable(true);
        });

        twoPane.setOnMouseClicked(event -> {
            if (gameService.getCurrentPlayer() != this.player) {
                return;
            }
            setClickedPane(twoPane, twoLabel);
            removeDiceListener(twosPropertyChangeListener);
            if (!(player.getPlayedFields().contains(Constants.getTwosField()))) {
                calculateUpperPartAndSetTotal(Constants.getTwo());
            }
            gameService.setPlayedField(Constants.getTwosField());
            parent.setDisable(true);
        });

        threePane.setOnMouseClicked(event -> {
            if (gameService.getCurrentPlayer() != this.player) {
                return;
            }
            setClickedPane(threePane, threeLabel);
            removeDiceListener(threesPropertyChangeListener);
            if (!(player.getPlayedFields().contains(Constants.getThreesField()))) {
                calculateUpperPartAndSetTotal(Constants.getThree());
            }
            gameService.setPlayedField(Constants.getThreesField());
            parent.setDisable(true);
        });

        fourPane.setOnMouseClicked(event -> {
            if (gameService.getCurrentPlayer() != this.player) {
                return;
            }
            setClickedPane(fourPane, fourLabel);
            removeDiceListener(foursPropertyChangeListener);
            if (!(player.getPlayedFields().contains(Constants.getFoursField()))) {
                calculateUpperPartAndSetTotal(Constants.getFour());
            }
            gameService.setPlayedField(Constants.getFoursField());
            parent.setDisable(true);
        });

        fivePane.setOnMouseClicked(event -> {
            if (gameService.getCurrentPlayer() != this.player) {
                return;
            }
            setClickedPane(fivePane, fiveLabel);
            removeDiceListener(fivesPropertyChangeListener);
            if (!(player.getPlayedFields().contains(Constants.getFivesField()))) {
                calculateUpperPartAndSetTotal(Constants.getFive());
            }
            gameService.setPlayedField(Constants.getFivesField());
            parent.setDisable(true);
        });

        sixPane.setOnMouseClicked(event -> {
            if (gameService.getCurrentPlayer() != this.player) {
                return;
            }
            setClickedPane(sixPane, sixLabel);
            removeDiceListener(sixesPropertyChangeListener);
            if (!(player.getPlayedFields().contains(Constants.getSixesField()))) {
                calculateUpperPartAndSetTotal(Constants.getSix());
            }
            gameService.setPlayedField(Constants.getSixesField());
            parent.setDisable(true);
        });

        threeKindPane.setOnMouseClicked(event -> {
            if (gameService.getCurrentPlayer() != this.player) {
                return;
            }
            setClickedPane(threeKindPane, threeKindLabel);
            removeDiceListener(threeKindPropertyChangeListener);
            if (!(player.getPlayedFields().contains(Constants.getThreeKindField()))) {
                gameService.calculateLowerPart(gameService.calculateKinds(Constants.getThree()));
            }
            gameService.setPlayedField(Constants.getThreeKindField());
            parent.setDisable(true);
        });

        fourKindPane.setOnMouseClicked(event -> {
            if (gameService.getCurrentPlayer() != this.player) {
                return;
            }
            setClickedPane(fourKindPane, fourKindLabel);
            removeDiceListener(fourKindPropertyChangeListener);
            if (!(player.getPlayedFields().contains(Constants.getFourKindField()))) {
                gameService.calculateLowerPart(gameService.calculateKinds(Constants.getFour()));
            }
            gameService.setPlayedField(Constants.getFourKindField());
            parent.setDisable(true);
        });

        fullHousePane.setOnMouseClicked(event -> {
            if (gameService.getCurrentPlayer() != this.player) {
                return;
            }
            setClickedPane(fullHousePane, fullHouseLabel);
            removeDiceListener(fullHousePropertyChangeListener);
            if (!(player.getPlayedFields().contains(Constants.getFullHouseField()))) {
                gameService.calculateLowerPart(gameService.calculateFullHouse());
            }
            gameService.setPlayedField(Constants.getFullHouseField());
            parent.setDisable(true);
        });

        smallPane.setOnMouseClicked(event -> {
            if (gameService.getCurrentPlayer() != this.player) {
                return;
            }
            setClickedPane(smallPane, smallLabel);
            removeDiceListener(smallStraightPropertyChangeListener);
            if (!(player.getPlayedFields().contains(Constants.getSmallStraightField()))) {
                gameService.calculateLowerPart(gameService.calculateStraights(Constants.getFour()));
            }
            gameService.setPlayedField(Constants.getSmallStraightField());
            parent.setDisable(true);
        });

        bigPane.setOnMouseClicked(event -> {
            if (gameService.getCurrentPlayer() != this.player) {
                return;
            }
            setClickedPane(bigPane, bigLabel);
            removeDiceListener(bigStraightPropertyChangeListener);
            if (!(player.getPlayedFields().contains(Constants.getBigStraightField()))) {
                gameService.calculateLowerPart(gameService.calculateStraights(Constants.getFive()));
            }
            gameService.setPlayedField(Constants.getBigStraightField());
            parent.setDisable(true);
        });

        yahtzeePane.setOnMouseClicked(event -> {

            if (gameService.getCurrentPlayer() != this.player) {
                return;
            }
            setClickedPane(yahtzeePane, yahtzeeLabel);

            if (!(player.getPlayedFields().contains(Constants.getYahtzeeField()))) {
                int yahtzeePoints = gameService.calculateYahtzee();
                gameService.calculateLowerPart(yahtzeePoints);
                gameService.setPlayedField(Constants.getYahtzeeField());
                removeDiceListener(yahtzeePropertyChangeListener);
            } else {
                int yahtzeePoints = gameService.calculateYahtzee();
                gameService.calculateLowerPart(yahtzeePoints);
                gameService.setPlayedField(Constants.getYahtzeeField());
                removeDiceListener(yahtzeePropertyChangeListener);
                gameService.setNextPlayer();
                parent.setDisable(true);
            }
        });

        chancePane.setOnMouseClicked(event -> {
            if (gameService.getCurrentPlayer() != this.player) {
                return;
            }
            setClickedPane(chancePane, chanceLabel);
            removeDiceListener(chancePropertyChangeListener);
            if (!(player.getPlayedFields().contains(Constants.getChanceField()))) {
                gameService.calculateLowerPart(gameService.calculateChance());
            }
            gameService.setPlayedField(Constants.getChanceField());
            parent.setDisable(true);
        });

        this.player.listeners().addPropertyChangeListener(Player.PROPERTY_CAN_PLAY, playerTurnPropertyChangeListener);

        gameService.checkWinner();

        return parent;
    }

    @Override
    public void destroy() {

        removeDiceListener(onesPropertyChangeListener);
        removeDiceListener(twosPropertyChangeListener);
        removeDiceListener(threesPropertyChangeListener);
        removeDiceListener(foursPropertyChangeListener);
        removeDiceListener(fivesPropertyChangeListener);
        removeDiceListener(sixesPropertyChangeListener);
        removeDiceListener(threeKindPropertyChangeListener);
        removeDiceListener(fourKindPropertyChangeListener);
        removeDiceListener(fullHousePropertyChangeListener);
        removeDiceListener(smallStraightPropertyChangeListener);
        removeDiceListener(bigStraightPropertyChangeListener);
        removeDiceListener(yahtzeePropertyChangeListener);
        removeDiceListener(chancePropertyChangeListener);

        this.player.listeners().removePropertyChangeListener(Player.PROPERTY_POINTS, scorePropertyChangeListener);
        this.player.listeners().removePropertyChangeListener(Player.PROPERTY_BONUS, bonusPropertyChangeListener);
        this.player.listeners().removePropertyChangeListener(Player.PROPERTY_UPPER_PART, upperPartPropertyChangeListener);
        this.player.listeners().removePropertyChangeListener(Player.PROPERTY_LOWER_PART, lowerPartPropertyChangeListener);
        this.player.listeners().removePropertyChangeListener(Player.PROPERTY_CAN_PLAY, playerTurnPropertyChangeListener);
        this.player.listeners().removePropertyChangeListener(Player.PROPERTY_CAN_PLAY, deactivateOpponentFieldPropertyChangeListener);
        this.player.listeners().removePropertyChangeListener(Player.PROPERTY_YAHTZEE_BONUS, yahtzeeBonusPropertyChangeListener);
        this.player.listeners().removePropertyChangeListener(Player.PROPERTY_ROLLS_COUNT, rollsCountPropertyChangeListener);
    }

    // HELPER MEHTODS

    private void setPlayerColor(Player player) {
        if (player.isCanPlay()) {
            playerNameLabel.setStyle("-fx-text-fill: #005b96; -fx-font-weight: bold; -fx-font-size: 16px;");
            playerPane.setStyle("-fx-background-color: #FFAF00;");

        } else {
            playerNameLabel.setStyle("-fx-text-fill: #000000; -fx-font-weight: normal; -fx-font-size: 14px;");
            playerPane.setStyle("-fx-background-color: default");
        }
    }

    private void setClickedPane(Parent pane, Label label) {
        pane.setStyle("-fx-background-color: #999");
        label.setStyle("-fx-text-fill: #000000");
    }

    private void calculateUpperPartAndSetTotal(int number) {
        gameService.calculateTotal(number);
        gameService.calculateUpperPart();
        totalLabel.setText(String.valueOf(player.getTotal()));
    }

    private void setColorLabel(Label label) {
        label.setStyle("-fx-text-fill: #000000");
    }


    private void setAllPropertyListeners() {
        onesPropertyChangeListener = this::onesPropertyChangeListener;
        twosPropertyChangeListener = this::twosPropertyChangeListener;
        threesPropertyChangeListener = this::threesPropertyChangeListener;
        foursPropertyChangeListener = this::foursPropertyChangeListener;
        fivesPropertyChangeListener = this::fivesPropertyChangeListener;
        sixesPropertyChangeListener = this::sixesPropertyChangeListener;
        threeKindPropertyChangeListener = this::threeKindPropertyChangeListener;
        fourKindPropertyChangeListener = this::fourKindPropertyChangeListener;
        fullHousePropertyChangeListener = this::fullHousePropertyChangeListener;
        smallStraightPropertyChangeListener = this::smallStraightPropertyChangeListener;
        bigStraightPropertyChangeListener = this::bigStraightPropertyChangeListener;
        yahtzeePropertyChangeListener = this::yahtzeePropertyListener;
        chancePropertyChangeListener = this::chancePropertyListener;
        scorePropertyChangeListener = this::scorePropertyListener;
        bonusPropertyChangeListener = this::bonusPropertyListener;
        upperPartPropertyChangeListener = this::upperPartPropertyListener;
        lowerPartPropertyChangeListener = this::lowerPartPropertyListener;
        playerTurnPropertyChangeListener = this::playerTurnPropertyListener;
        deactivateOpponentFieldPropertyChangeListener = this::deactivateOpponentFieldPropertyListener;
        yahtzeeBonusPropertyChangeListener = this::yahtzeeBonusPropertyListener;
        rollsCountPropertyChangeListener = this::rollsCountPropertyListener;

        addDicesListener(onesPropertyChangeListener);
        addDicesListener(twosPropertyChangeListener);
        addDicesListener(threesPropertyChangeListener);
        addDicesListener(foursPropertyChangeListener);
        addDicesListener(fivesPropertyChangeListener);
        addDicesListener(sixesPropertyChangeListener);
        addDicesListener(threeKindPropertyChangeListener);
        addDicesListener(fourKindPropertyChangeListener);
        addDicesListener(fullHousePropertyChangeListener);
        addDicesListener(smallStraightPropertyChangeListener);
        addDicesListener(bigStraightPropertyChangeListener);
        addDicesListener(yahtzeePropertyChangeListener);
        addDicesListener(chancePropertyChangeListener);

        this.player.listeners().addPropertyChangeListener(Player.PROPERTY_POINTS, scorePropertyChangeListener);
        this.player.listeners().addPropertyChangeListener(Player.PROPERTY_BONUS, bonusPropertyChangeListener);
        this.player.listeners().addPropertyChangeListener(Player.PROPERTY_UPPER_PART, upperPartPropertyChangeListener);
        this.player.listeners().addPropertyChangeListener(Player.PROPERTY_LOWER_PART, lowerPartPropertyChangeListener);
        this.player.listeners().addPropertyChangeListener(Player.PROPERTY_CAN_PLAY, deactivateOpponentFieldPropertyChangeListener);
        this.player.listeners().addPropertyChangeListener(Player.PROPERTY_ROLLS_COUNT, rollsCountPropertyChangeListener);
    }


    // Events PCLs
    private void onesPropertyChangeListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            oneLabel.setText(String.valueOf(gameService.calculateOnlyNumbers(Constants.getOne())));
        }
    }

    private void twosPropertyChangeListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            twoLabel.setText(String.valueOf(gameService.calculateOnlyNumbers(Constants.getTwo())));
        }
    }

    private void threesPropertyChangeListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            threeLabel.setText(String.valueOf(gameService.calculateOnlyNumbers(Constants.getThree())));
        }
    }

    private void foursPropertyChangeListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            fourLabel.setText(String.valueOf(gameService.calculateOnlyNumbers(Constants.getFour())));
        }
    }

    private void fivesPropertyChangeListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            fiveLabel.setText(String.valueOf(gameService.calculateOnlyNumbers(Constants.getFive())));
        }
    }

    private void sixesPropertyChangeListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            sixLabel.setText(String.valueOf(gameService.calculateOnlyNumbers(Constants.getSix())));
        }
    }

    private void threeKindPropertyChangeListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            threeKindLabel.setText(String.valueOf(gameService.calculateKinds(Constants.getThree())));
        }
    }

    private void fourKindPropertyChangeListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            fourKindLabel.setText(String.valueOf(gameService.calculateKinds(Constants.getFour())));
        }
    }

    private void fullHousePropertyChangeListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            fullHouseLabel.setText(String.valueOf(gameService.calculateFullHouse()));
        }
    }

    private void smallStraightPropertyChangeListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            smallLabel.setText(String.valueOf(gameService.calculateStraights(Constants.getFour())));
        }
    }

    private void bigStraightPropertyChangeListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            bigLabel.setText(String.valueOf(gameService.calculateStraights(Constants.getFive())));
        }
    }

    private void yahtzeePropertyListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            yahtzeeLabel.setText(String.valueOf(gameService.calculateYahtzee()));

        }
    }

    private void yahtzeeBonusPropertyListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            if (player.getYahtzeeBonus() == Constants.getYahtzeeBonus()) {
                gameService.calculateLowerPart(Constants.getYahtzeeBonus());
                yahtzeePane.setStyle("-fx-background-color: #FDE100");
                yahtzeeLabel.setText(String.valueOf(Constants.getYahtzeeBonus() + Constants.getYahtzee()));
            }
        }
    }

    private void chancePropertyListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            chanceLabel.setText(String.valueOf(gameService.calculateChance()));
        }
    }

    private void scorePropertyListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            scoreLabel.setText(String.valueOf(gameService.getScore()));
        }
    }

    private void bonusPropertyListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            setColorLabel(bonusLabel);
            bonusLabel.setText(String.valueOf(player.getBonus()));
        }
    }

    private void upperPartPropertyListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            setColorLabel(upperLabel);
            setColorLabel(secondUpperLabel);
            upperLabel.setText(String.valueOf(gameService.calculateUpperPart()));
            secondUpperLabel.setText(String.valueOf(gameService.calculateUpperPart()));
            scoreLabel.setText(String.valueOf(player.getPoints()));
        }
    }

    private void lowerPartPropertyListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            setColorLabel(lowerLabel);
            lowerLabel.setText(String.valueOf(player.getLowerPart()));
            scoreLabel.setText(String.valueOf(player.getPoints()));
        }
    }

    private void addDicesListener(PropertyChangeListener propertyChangeListener) {
        for (Dice dice : dices) {
            dice.listeners().addPropertyChangeListener(Dice.PROPERTY_NUMBER, propertyChangeListener);
        }
    }

    private void removeDiceListener(PropertyChangeListener propertyChangeListener) {
        for (Dice dice : dices) {
            dice.listeners().removePropertyChangeListener(Dice.PROPERTY_NUMBER, propertyChangeListener);
        }
    }

    private void playerTurnPropertyListener(PropertyChangeEvent propertyChangeEvent) {
        setPlayerColor(this.player);
        if (player.isCanPlay()) {
            parent.setDisable(false);
        } else {
            parent.setDisable(true);
        }
    }

    private void deactivateOpponentFieldPropertyListener(PropertyChangeEvent propertyChangeEvent) {
        // The opponent's sub controller can't be used by the actual player
        if (player.isCanPlay()) {
            parent.setDisable(false);
        } else {
            parent.setDisable(true);
        }
        setPlayerColor(this.player);
    }

    private void rollsCountPropertyListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer() == this.player) {
            int newRollsCount = (int) propertyChangeEvent.getNewValue();

            if (newRollsCount == 0) {
                parent.setDisable(true);
            } else {
                parent.setDisable(false);
            }
        } else {
            parent.setDisable(true);
        }
    }
}
