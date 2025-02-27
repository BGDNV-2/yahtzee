package de.uniks.pmws2425.yahtzee.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import de.uniks.pmws2425.yahtzee.App;
import de.uniks.pmws2425.yahtzee.Constants;
import de.uniks.pmws2425.yahtzee.model.Player;
import de.uniks.pmws2425.yahtzee.service.GameService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;


public class SetupController implements Controller {

    private App app;
    private Parent parent;
    private boolean isSeeded;
    private GameService gameService;
    private List<Player> players = new ArrayList<>();
    private ObjectMapper objectMapper = new ObjectMapper();

    public SetupController(App app, GameService gameService) {
        this.app = app;
        this.gameService = gameService;

        if (Files.notExists(Path.of(Constants.getDataFolderName()))) {
            try {
                Files.createDirectory(Path.of(Constants.getDataFolderName()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }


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

    @FXML
    public TableView<Player> scoreBoard;

    @FXML
    public TableColumn<Player, String> name;

    @FXML
    public TableColumn<Player, String> wins;

    @FXML
    public TableColumn<Player, String> losses;

    @FXML
    public TableColumn<Player, String> bestScore;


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


        startButton.setOnAction(event -> {
            setStartButton();
        });


    }

    @Override
    public Parent render() throws IOException {

        List<Player> playerList = loadScoreBoard();
        wins.setCellValueFactory(new PropertyValueFactory<>("wins"));
        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        losses.setCellValueFactory(new PropertyValueFactory<>("losses"));
        bestScore.setCellValueFactory(new PropertyValueFactory<>("bestScore"));

        scoreBoard.setItems(FXCollections.observableArrayList(playerList));

        return parent;
    }

    @Override
    public void destroy() {
        this.players = null;
        this.app = null;
        this.gameService = null;
    }

    private void setStartButton() {

        players.clear();

        for (int i = 0; i < getNameFields().size(); i++) {
            if (!getNameFields().get(i).getText().isEmpty()) {
                players.add(new Player().setName(getNameFields().get(i).getText()));
            }
        }

        for (int i = 0; i < players.size(); i++) {
            for (int j = i + 1; j < players.size(); j++) {
                if (players.get(i).getName().equals(players.get(j).getName())) {
                    players.get(j).setName(players.get(j).getName() + 1);
                }
            }
        }

        if (!players.isEmpty()) {
            players.getFirst().setCanPlay(true);
        }

        if (players.size() >= Constants.getMinPlayerCount()) {

            gameService.setPlayers(players);
            InGameController inGameController = new InGameController(app, gameService);
            inGameController.init();
            app.show(inGameController);
        } else {
            System.out.println("Not enough players! (Min. 2 - Max. 4)");
        }
    }


    // HELPER METHODS
    private List<TextField> getNameFields() {
        List<TextField> textFields = new ArrayList<>();
        textFields.add(playerOneNameTextField);
        textFields.add(playerTwoNameTextField);
        textFields.add(playerThreeNameTextField);
        textFields.add(playerFourNameTextField);
        return textFields;
    }

    private List<Player> loadScoreBoard() {
        String fileName = Constants.getDataFolderName() + "/" + "scoreboard.json";
        File file = new File(fileName);
        List<Player> players;
        try {
            if (Files.notExists(Paths.get(fileName))) {
                players = new ArrayList<>();
                objectMapper.writeValue(file, players);
            }
            players = new ArrayList<>(List.of(objectMapper.readValue(Paths.get(fileName).toFile(), Player[].class)));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        for (int i = 0; i < players.size(); i++) {
            for (int j = 0; j < players.size() - i - 1; j++) {
                if (players.get(j).getWins() < players.get(j + 1).getWins()) {
                    Player tempPlayer = players.get(j);
                    players.set(j, players.get(j + 1));
                    players.set(j + 1, tempPlayer);
                }
            }
        }


        return players;
    }

}
