package de.uniks.pmws2425.yahtzee.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import de.uniks.pmws2425.yahtzee.App;
import de.uniks.pmws2425.yahtzee.Constants;
import de.uniks.pmws2425.yahtzee.controller.subcontroller.ResultSubViewController;
import de.uniks.pmws2425.yahtzee.model.Player;
import de.uniks.pmws2425.yahtzee.service.GameService;
import de.uniks.pmws2425.yahtzee.service.ResourceService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

public class ResultController implements Controller {

    private final App app;
    private final GameService gameService;
    private Parent parent;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @FXML
    public Text winnerText;

    @FXML
    public VBox scoreContainer;

    @FXML
    public Button backToStartButton;

    @FXML
    public ImageView diceOneImageView;

    @FXML
    public ImageView diceTwoImageView;
    private Player player;


    public ResultController(App app, GameService gameService) {
        this.app = app;
        this.gameService = gameService;
    }

    @Override
    public String getTitle() {
        return "Yahtzee - We Got A Winner";
    }

    @Override
    public void init() {
        final FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/de/uniks/pmws2425/yahtzee/view/Result.fxml"));
        fxmlLoader.setController(this);

        try {
            parent = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // Gimmick for the dices at the winner
        diceOneImageView.setImage(ResourceService.loadDiceDummyImage(gameService.getGame().getWinner().getPoints() % 6));
        diceTwoImageView.setImage(ResourceService.loadDiceDummyImage(gameService.getGame().getWinner().getPoints() % 6));

        if ((gameService.checkWinner() != null) && (gameService.checkWinner().getFirst().getPoints() != gameService.checkWinner().get(1).getPoints())) {
            winnerText.setText("WINNER: " + gameService.getGame().getWinner().getName());
        } else {
            winnerText.setText("DRAW");
        }

        backToStartButton.setOnAction(event -> {
            setBackToStartButton();
        });
    }

    @Override
    public Parent render() throws IOException {

        for (Player player : this.gameService.checkWinner()) {
            ResultSubViewController resultSubViewController = new ResultSubViewController(gameService, app, player);
            resultSubViewController.init();
            scoreContainer.getChildren().add(resultSubViewController.render());
            app.show(resultSubViewController);
        }

        return parent;
    }

    @Override
    public void destroy() {
    }

    private void setBackToStartButton() {
        savePlayerStats();
        SetupController setupController = new SetupController(app, gameService);
        setupController.init();
        app.show(setupController);
        destroy();
    }

    public void savePlayerStats() {
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        List<Player> players = this.gameService.getPlayers();
        String fileName = Constants.getDataFolderName() + "/scoreboard.json";
        try {
            this.objectMapper.writeValue(Paths.get(fileName).toFile(), players);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        // TODO: Save
    }

}
