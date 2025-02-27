package de.uniks.pmws2425.yahtzee;

import de.uniks.pmws2425.yahtzee.controller.Controller;
import de.uniks.pmws2425.yahtzee.controller.SetupController;
import de.uniks.pmws2425.yahtzee.service.GameService;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private Stage stage;
    private Controller controller;
    private GameService gameService;
    private boolean isSeeded;


    @Override
    public void start(Stage primaryStage) throws Exception {
        this.stage = primaryStage;
        this.gameService = new GameService(isSeeded);
        primaryStage.setScene(new Scene(new Label("Loading...")));
        primaryStage.setTitle("Yahtzee");

        show(new SetupController(this, this.gameService));
        primaryStage.show();
        primaryStage.setOnCloseRequest(event -> {
            controller.destroy();
        });
    }

    public GameService getGameService() {
        return gameService;
    }

    public void show(Controller controller) {
        controller.init();
        try {
            stage.getScene().setRoot(controller.render());
            stage.sizeToScene();
        } catch (IOException ex) {
            ex.printStackTrace();
            return;
        }

        if (this.controller != null) {
            this.controller.destroy();
        }
        this.controller = controller;
        stage.setTitle(controller.getTitle());
    }
}
