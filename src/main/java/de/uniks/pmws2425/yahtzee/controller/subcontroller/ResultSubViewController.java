package de.uniks.pmws2425.yahtzee.controller.subcontroller;

import de.uniks.pmws2425.yahtzee.App;
import de.uniks.pmws2425.yahtzee.controller.Controller;
import de.uniks.pmws2425.yahtzee.model.Player;
import de.uniks.pmws2425.yahtzee.service.GameService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;

import java.io.IOException;

public class ResultSubViewController implements Controller {

    private GameService gameService;
    private App app;
    private Parent parent;
    private Player player;

    public ResultSubViewController(GameService gameService, App app, Player player) {
        this.gameService = gameService;
        this.app = app;
        this.player = player;
    }

    @FXML
    private Label winnerLabel;

    @Override
    public String getTitle() {
        return "";
    }

    @Override
    public void init() {
        final FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/de/uniks/pmws2425/yahtzee/view/subview/ResultSubView.fxml"));
        fxmlLoader.setController(this);

        try {
            parent = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Parent render() throws IOException {
        if (gameService.getGame().getWinner() == player) {
            winnerLabel.setText("WINNER: " + gameService.getGame().getWinner().getName());
            winnerLabel.setStyle("-fx-text-fill: red;");
        }
        winnerLabel.setText(player.getName() + " - Points: " + player.getPoints());
        return parent;
    }

    @Override
    public void destroy() {
        this.gameService = null;
        this.app = null;
    }
}
