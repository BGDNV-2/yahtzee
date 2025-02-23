package de.uniks.pmws2425.yahtzee.controller;

import de.uniks.pmws2425.yahtzee.App;
import de.uniks.pmws2425.yahtzee.Constants;
import de.uniks.pmws2425.yahtzee.model.Player;
import de.uniks.pmws2425.yahtzee.service.GameService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class SetupController implements Controller{

    private final App app;
    private Parent parent;
    private boolean isSeeded;
    private final GameService gameService;
    private List<Player> players = new ArrayList<>();

    public SetupController(App app, GameService gameService) {
        this.app = app;
        this.gameService = gameService;
    }


    @FXML
    public VBox savesContainer;

    @FXML
    public Button startButton;


    @FXML
    public TextField playerOneNameTextField;

    @FXML
    public TextField playerTwoNameTextField;

    @FXML
    public TextField playerThreeNameTextField;

    @FXML
    public TextField playerFourNameTextField;


    @Override
    public String getTitle() {
        return "Yahtzee - Main Menu";
    }

    @Override
    public void init() {
        final FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/de/uniks/pmws2425/yahtzee/view/Setup.fxml"));
        fxmlLoader.setController(this);

        try {
            parent = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        startButton.setOnAction(event -> {setStartButton();});



    }

    @Override
    public Parent render() throws IOException {
        return parent;
    }

    @Override
    public void destroy() {

    }

    private void setStartButton() {

        players.clear();

        for (int i = 0; i < getNameFields().size(); i++) {
            if (!getNameFields().get(i).getText().isEmpty()) {
                players.add(new Player().setName(getNameFields().get(i).getText()));
            }
        }

        if (!players.isEmpty()) {
            players.getFirst().setCanPlay(true);
        }

        if (players.size() >= Constants.getMinPlayerCount()) {

            gameService.setPlayers(players);
            InGameController inGameController = new InGameController(app, gameService ,isSeeded);
            inGameController.init();
            app.show(inGameController);
        } else {
            System.out.println("Not enough players! (Min. 2 - Max. 4)");
        }
    }

    // HELPER METHODS

    public List<Player> getPlayers() {
        return players;
    }

    private List<TextField> getNameFields() {
        List<TextField> textFields = new ArrayList<>();
        textFields.add(playerOneNameTextField);
        textFields.add(playerTwoNameTextField);
        textFields.add(playerThreeNameTextField);
        textFields.add(playerFourNameTextField);
        return textFields;
    }

}
