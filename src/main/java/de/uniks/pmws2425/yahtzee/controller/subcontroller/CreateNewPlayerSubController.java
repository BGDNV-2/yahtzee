package de.uniks.pmws2425.yahtzee.controller.subcontroller;

import de.uniks.pmws2425.yahtzee.App;
import de.uniks.pmws2425.yahtzee.controller.Controller;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.io.IOException;

public class CreateNewPlayerSubController implements Controller {

    private Parent parent;
    private App app;

    public CreateNewPlayerSubController(App app) {
        this.app = app;
    }

    @FXML
    private Text playerName;

    @FXML
    private TextField nameTextField;

    @Override
    public String getTitle() {
        return "";
    }

    @Override
    public void init() {
        final FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/de/uniks/pmws2425/yahtzee/view/subview/SetupCreatePlayerSubView.fxml"));
        fxmlLoader.setController(this);

        try {
            parent = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Parent render() throws IOException {
        return parent;
    }

    @Override
    public void destroy() {

    }


    // GETTER METHODS

    public TextField getNameTextField() {
        return nameTextField;
    }

}
