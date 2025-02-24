package de.uniks.pmws2425.yahtzee.controller;

import de.uniks.pmws2425.yahtzee.Constants;
import de.uniks.pmws2425.yahtzee.controller.subcontroller.PlayerViewSubController;
import de.uniks.pmws2425.yahtzee.model.Dice;
import de.uniks.pmws2425.yahtzee.model.Player;
import de.uniks.pmws2425.yahtzee.service.GameService;
import de.uniks.pmws2425.yahtzee.service.ResourceService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.IOException;
import java.util.List;

import de.uniks.pmws2425.yahtzee.App;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;

public class InGameController implements Controller {

    private final App app;
    private final GameService gameService;
    private Parent parent;
    private final List<Player> players;
    private final Player player;

    private PropertyChangeListener canPlayPropertyChangeListener;
    private PropertyChangeListener rollsCountPropertyChangeListener;
    private PropertyChangeListener lockedDicePropertyChangeListener;
    private PropertyChangeListener playedFieldsPropertyChangeListener;


    public InGameController(App app, GameService gameService) {
        this.app = app;
        this.gameService = gameService;

        this.players = gameService.getPlayers();
        this.player = players.getFirst();
    }

    @FXML
    public Button leaveButton;

    @FXML
    public HBox playerContainer;

    @FXML
    public ImageView oneImageView;

    @FXML
    public ImageView twoImageView;

    @FXML
    public ImageView threeImageView;

    @FXML
    public ImageView fourImageView;

    @FXML
    public ImageView fiveImageView;

    @FXML
    public ImageView sixImageView;

    @FXML
    public ImageView diceOneImageView;

    @FXML
    public ImageView diceTwoImageView;

    @FXML
    public ImageView diceThreeImageView;

    @FXML
    public ImageView diceFourImageView;

    @FXML
    public ImageView diceFiveImageView;

    @FXML
    public Button rollButton;

    @FXML
    public Text rollCountText;

    @Override
    public String getTitle() {
        return "Yahtzee - InGame";
    }

    @Override
    public void init() {
        final FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/de/uniks/pmws2425/yahtzee/view/InGame.fxml"));
        fxmlLoader.setController(this);

        try {
            parent = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // Dummy Dices in the table
        oneImageView.setImage(ResourceService.loadDiceDummyImage(1));
        twoImageView.setImage(ResourceService.loadDiceDummyImage(2));
        threeImageView.setImage(ResourceService.loadDiceDummyImage(3));
        fourImageView.setImage(ResourceService.loadDiceDummyImage(4));
        fiveImageView.setImage(ResourceService.loadDiceDummyImage(5));
        sixImageView.setImage(ResourceService.loadDiceDummyImage(6));

        // Begin state for the dices
        diceOneImageView.setImage(ResourceService.loadDiceImage(gameService.getDices().getFirst()));
        diceTwoImageView.setImage(ResourceService.loadDiceImage(gameService.getDices().get(1)));
        diceThreeImageView.setImage(ResourceService.loadDiceImage(gameService.getDices().get(2)));
        diceFourImageView.setImage(ResourceService.loadDiceImage(gameService.getDices().get(3)));
        diceFiveImageView.setImage(ResourceService.loadDiceImage(gameService.getDices().get(4)));

        leaveButton.setOnAction(event -> setLeaveButton());
        rollButton.setOnAction(event -> setRollButton());

        rollCountText.setText(String.valueOf(Constants.getMaxRollCount() - player.getRollsCount()));
    }

    @Override
    public Parent render() throws IOException {

        diceOneImageView.setOnMouseClicked(event -> {setLockingDice(0, diceOneImageView);});
        diceTwoImageView.setOnMouseClicked(event -> {setLockingDice(1, diceTwoImageView);});
        diceThreeImageView.setOnMouseClicked(event -> {setLockingDice(2, diceThreeImageView);});
        diceFourImageView.setOnMouseClicked(event -> {setLockingDice(3, diceFourImageView);});
        diceFiveImageView.setOnMouseClicked(event -> {setLockingDice(4, diceFiveImageView);});


        // PCLs
        canPlayPropertyChangeListener = this::canPlayPropertyListener;
        rollsCountPropertyChangeListener = this::rollsCountPropertyListener;
        lockedDicePropertyChangeListener = this::lockedDicePropertyListener;
        playedFieldsPropertyChangeListener = this::playedFieldsPropertyListener;

        for (Player player : gameService.getPlayers()) {
            player.listeners().addPropertyChangeListener(Player.PROPERTY_ROLLS_COUNT, rollsCountPropertyChangeListener);
            player.listeners().addPropertyChangeListener(Player.PROPERTY_CAN_PLAY, canPlayPropertyChangeListener);
            player.listeners().addPropertyChangeListener(Player.PROPERTY_PLAYED_FIELDS,playedFieldsPropertyChangeListener);
        }

        for (Dice dice : gameService.getDices()) {
            dice.listeners().addPropertyChangeListener(Dice.PROPERTY_IS_SELECTED,lockedDicePropertyChangeListener);
        }


        playerContainer.getChildren().clear();


        for (Player player : players) {
            PlayerViewSubController playerViewSubController = new PlayerViewSubController(app, player, gameService);
            playerViewSubController.init();
            Parent render = playerViewSubController.render();
            playerContainer.getChildren().add(render);

        }

        if (gameService.getGame().getWinner() != null) {

        }

        return parent;
    }

    @Override
    public void destroy() {
        for (Player player : gameService.getPlayers()) {
            player.listeners().removePropertyChangeListener(Player.PROPERTY_ROLLS_COUNT, rollsCountPropertyChangeListener);
            player.listeners().removePropertyChangeListener(Player.PROPERTY_CAN_PLAY, canPlayPropertyChangeListener);
            player.listeners().removePropertyChangeListener(Player.PROPERTY_PLAYED_FIELDS, playedFieldsPropertyChangeListener);
        }

        for (Dice dice : gameService.getDices()) {
            dice.listeners().removePropertyChangeListener(Dice.PROPERTY_IS_SELECTED, lockedDicePropertyChangeListener);
        }


    }

    private void setLeaveButton() {
        SetupController setupController = new SetupController(app, gameService);
        setupController.init();
        app.show(setupController);
    }

    private void setRollButton() {

        if (rollButton.getText().equals(Constants.getNextPlayer())) {
            gameService.setNextPlayer();
            rollButton.setText(Constants.getRoll());
            diceOneImageView.setImage(ResourceService.deleteDiceImage());
            diceTwoImageView.setImage(ResourceService.deleteDiceImage());
            diceThreeImageView.setImage(ResourceService.deleteDiceImage());
            diceFourImageView.setImage(ResourceService.deleteDiceImage());
            diceFiveImageView.setImage(ResourceService.deleteDiceImage());
            rollButton.setDisable(false);
            rollCountText.setText(String.valueOf(Constants.getMaxRollCount() - player.getRollsCount()));
            return;
        }

        if (gameService.getCurrentPlayer().getRollsCount() >= Constants.getMaxRollCount()) {
            rollButton.setDisable(true);
            return;
        }

        gameService.roll();
        gameService.calculateYahtzee();

        if (gameService.getDices().getFirst().isIsSelected()) {
            diceOneImageView.setImage(ResourceService.loadLockedDiceImage(gameService.getDices().getFirst()));
        } else {
            diceOneImageView.setImage(ResourceService.loadDiceImage(gameService.getDices().getFirst()));
        }

        if (gameService.getDices().get(1).isIsSelected()) {
            diceTwoImageView.setImage(ResourceService.loadLockedDiceImage(gameService.getDices().get(1)));
        } else {
            diceTwoImageView.setImage(ResourceService.loadDiceImage(gameService.getDices().get(1)));
        }

        if (gameService.getDices().get(2).isIsSelected()) {
            diceThreeImageView.setImage(ResourceService.loadLockedDiceImage(gameService.getDices().get(2)));
        } else {
            diceThreeImageView.setImage(ResourceService.loadDiceImage(gameService.getDices().get(2)));
        }

        if (gameService.getDices().get(3).isIsSelected()) {
            diceFourImageView.setImage(ResourceService.loadLockedDiceImage(gameService.getDices().get(3)));
        } else {
            diceFourImageView.setImage(ResourceService.loadDiceImage(gameService.getDices().get(3)));
        }

        if (gameService.getDices().get(4).isIsSelected()) {
            diceFiveImageView.setImage(ResourceService.loadLockedDiceImage(gameService.getDices().get(4)));
        } else {
            diceFiveImageView.setImage(ResourceService.loadDiceImage(gameService.getDices().get(4)));
        }

        if (gameService.getCurrentPlayer().getRollsCount() >= Constants.getMaxRollCount()) {
            rollButton.setDisable(true);
        } else {
            rollButton.setText("ROLL");
        }


    }

    private void setLockingDice(int index, ImageView imageView) {
        List<Dice> dices = gameService.getDices();
        Dice lockedDice = dices.get(index);

        if (!lockedDice.isIsSelected()) {
            lockedDice.setIsSelected(true);
            imageView.setImage(ResourceService.loadLockedDiceImage(dices.get(index)));
        } else {
            lockedDice.setIsSelected(false);
            imageView.setImage(ResourceService.loadDiceImage(dices.get(index)));
        }
    }



    // Events PCLs
    private void canPlayPropertyListener(PropertyChangeEvent propertyChangeEvent) {
        if (gameService.getCurrentPlayer().isCanPlay()) {
            rollCountText.setText(String.valueOf(Constants.getMaxRollCount() - gameService.getCurrentPlayer().getRollsCount()));
            rollButton.setDisable(false);
        }
    }

    private void rollsCountPropertyListener(PropertyChangeEvent propertyChangeEvent) {
        rollButton.setDisable(false);
        rollCountText.setText(String.valueOf(Constants.getMaxRollCount() - gameService.getCurrentPlayer().getRollsCount()));
    }
    private void lockedDicePropertyListener(PropertyChangeEvent propertyChangeEvent) {

    }

    private void playedFieldsPropertyListener(PropertyChangeEvent propertyChangeEvent) {
        rollButton.setText("Next Player");
        rollCountText.setText(String.valueOf(Constants.getMaxRollCount() - gameService.getCurrentPlayer().getRollsCount()));
        rollButton.setDisable(false);
    }
}