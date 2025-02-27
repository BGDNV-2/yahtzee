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

    @FXML
    public ImageView selectedDiceImageView;

    @FXML
    public ImageView normalDiceImageView;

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
        oneImageView.setImage(ResourceService.loadDiceDummyImage(Constants.getOne()));
        twoImageView.setImage(ResourceService.loadDiceDummyImage(Constants.getTwo()));
        threeImageView.setImage(ResourceService.loadDiceDummyImage(Constants.getThree()));
        fourImageView.setImage(ResourceService.loadDiceDummyImage(Constants.getFour()));
        fiveImageView.setImage(ResourceService.loadDiceDummyImage(Constants.getFive()));
        sixImageView.setImage(ResourceService.loadDiceDummyImage(Constants.getSix()));
        normalDiceImageView.setImage(ResourceService.loadDiceDummyImage(Constants.getSix()));
        selectedDiceImageView.setImage(ResourceService.loadDiceDummyImage(Constants.getDummyDice()));

        leaveButton.setOnAction(event -> setLeaveButton());
        rollButton.setOnAction(event -> setRollButton());

        rollCountText.setText(String.valueOf(Constants.getMaxRollCount() - player.getRollsCount()));
    }

    @Override
    public Parent render() throws IOException {

        diceOneImageView.setOnMouseClicked(event -> {
            setLockingDice(Constants.getZero(), diceOneImageView);
        });
        diceTwoImageView.setOnMouseClicked(event -> {
            setLockingDice(Constants.getOne(), diceTwoImageView);
        });
        diceThreeImageView.setOnMouseClicked(event -> {
            setLockingDice(Constants.getTwo(), diceThreeImageView);
        });
        diceFourImageView.setOnMouseClicked(event -> {
            setLockingDice(Constants.getThree(), diceFourImageView);
        });
        diceFiveImageView.setOnMouseClicked(event -> {
            setLockingDice(Constants.getFour(), diceFiveImageView);
        });


        // PCLs
        canPlayPropertyChangeListener = this::canPlayPropertyListener;
        rollsCountPropertyChangeListener = this::rollsCountPropertyListener;
        playedFieldsPropertyChangeListener = this::playedFieldsPropertyListener;

        for (Player player : gameService.getPlayers()) {
            player.listeners().addPropertyChangeListener(Player.PROPERTY_ROLLS_COUNT, rollsCountPropertyChangeListener);
            player.listeners().addPropertyChangeListener(Player.PROPERTY_CAN_PLAY, canPlayPropertyChangeListener);
            player.listeners().addPropertyChangeListener(Player.PROPERTY_PLAYED_FIELDS, playedFieldsPropertyChangeListener);
        }


        playerContainer.getChildren().clear();

        for (Player player : players) {
            PlayerViewSubController playerViewSubController = new PlayerViewSubController(app, player, gameService);
            playerViewSubController.init();
            Parent render = playerViewSubController.render();
            playerContainer.getChildren().add(render);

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
    }

    private void setLeaveButton() {
        SetupController setupController = new SetupController(app, gameService);
        setupController.init();
        app.show(setupController);
        destroy();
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

            Player newPlayer = gameService.getCurrentPlayer();

            rollCountText.setText(String.valueOf(Constants.getMaxRollCount() - newPlayer.getRollsCount()));
            rollButton.setDisable(false);
            return;
        }

        if (gameService.getCurrentPlayer().getRollsCount() >= Constants.getMaxRollCount()) {
            rollButton.setDisable(true);
            return;
        }

        gameService.roll();
        gameService.calculateYahtzee();

        toggleDice(Constants.getZero(), diceOneImageView);
        toggleDice(Constants.getOne(), diceTwoImageView);
        toggleDice(Constants.getTwo(), diceThreeImageView);
        toggleDice(Constants.getThree(), diceFourImageView);
        toggleDice(Constants.getFour(), diceFiveImageView);

        if (gameService.getCurrentPlayer().getRollsCount() >= Constants.getMaxRollCount()) {
            rollButton.setDisable(true);
        } else {
            rollButton.setText(Constants.getRoll());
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

    private void playedFieldsPropertyListener(PropertyChangeEvent propertyChangeEvent) {
        rollButton.setText(Constants.getNextPlayer());
        rollCountText.setText(String.valueOf(Constants.getMaxRollCount() - gameService.getCurrentPlayer().getRollsCount()));
        rollButton.setDisable(false);

        if (gameService.checkWinner() != null) {
            ResultController resultController = new ResultController(app, gameService);
            resultController.init();
            app.show(resultController);
        }
    }

    // HELPER METHODS
    private void toggleDice(int diceNumber, ImageView imageView) {
        if (gameService.getDices().get(diceNumber).isIsSelected()) {
            imageView.setImage(ResourceService.loadLockedDiceImage(gameService.getDices().get(diceNumber)));
        } else {
            imageView.setImage(ResourceService.loadDiceImage(gameService.getDices().get(diceNumber)));
        }
    }

}