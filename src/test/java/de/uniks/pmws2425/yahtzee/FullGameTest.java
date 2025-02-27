package de.uniks.pmws2425.yahtzee;


import de.uniks.pmws2425.yahtzee.service.GameService;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class FullGameTest extends ApplicationTest {
    private App app;
    private Stage stage;
    private GameService gameService;

    @Override
    public void start(Stage stage) throws Exception {
        this.stage = stage;
        gameService = new GameService(true);
        app = new App();
        stage.setY(50);
        app.start(stage);

    }

    @Test
    void twoPlayersTest() {
        // Start the app and check window title
        Assertions.assertEquals("Yahtzee - Main Menu", stage.getTitle());

        // Fill the text field with "Andrew"
        clickOn("#playerOneNameTextField");
        write("Andrew");
        // Fill the text field with "Andrew"
        clickOn("#playerTwoNameTextField");
        write("Alex");
        clickOn("#startButton");
        gameService = app.getGameService();

        Assertions.assertEquals(2, gameService.getPlayers().size());
        Assertions.assertEquals("Andrew", gameService.getPlayers().get(0).getName());
        Assertions.assertEquals("Alex", gameService.getPlayers().get(1).getName());
        HBox playerContainer = lookup("#playerContainer").queryAs(HBox.class);
        ObservableList<Node> children = playerContainer.getChildren();

        // Check if the names of the players are in the dynamically created table
        for (int i = 0; i < children.size(); i++) {
            Node node = children.get(i);
            if (node instanceof Label playerLabel) {
                String playerName = gameService.getPlayers().get(i).getName();
                Assertions.assertEquals(playerName, playerLabel.getText());
            }
        }
        sleep(1000);
        clickOn("#leaveButton");
    }


    @Test
    void threePlayersTest() {

        // Fill the text field with "Andrew"
        clickOn("#playerOneNameTextField");
        write("Andrew");
        // Fill the text field with "Andrew"
        clickOn("#playerTwoNameTextField");
        write("Alex");
        clickOn("#playerThreeNameTextField");
        write("Anna");
        clickOn("#startButton");
        gameService = app.getGameService();

        Assertions.assertEquals(3, gameService.getPlayers().size());
        Assertions.assertEquals("Andrew", gameService.getPlayers().get(0).getName());
        Assertions.assertEquals("Alex", gameService.getPlayers().get(1).getName());
        Assertions.assertEquals("Anna", gameService.getPlayers().get(2).getName());
        HBox playerContainer = lookup("#playerContainer").queryAs(HBox.class);
        ObservableList<Node> children = playerContainer.getChildren();

        // Check if the names of the players are in the dynamically created table
        for (int i = 0; i < children.size(); i++) {
            Node node = children.get(i);
            if (node instanceof Label playerLabel) {
                String playerName = gameService.getPlayers().get(i).getName();
                Assertions.assertEquals(playerName, playerLabel.getText());
            }
        }
        sleep(1000);
        clickOn("#leaveButton");
    }

    @Test
    void fourPlayersTest() {

        // Fill the text field with "Andrew"
        clickOn("#playerOneNameTextField");
        write("Andrew");
        // Fill the text field with "Andrew"
        clickOn("#playerTwoNameTextField");
        write("Alex");
        clickOn("#playerThreeNameTextField");
        write("Anna");
        clickOn("#playerFourNameTextField");
        write("Alice");
        clickOn("#startButton");
        gameService = app.getGameService();

        Assertions.assertEquals(4, gameService.getPlayers().size());
        Assertions.assertEquals("Andrew", gameService.getPlayers().get(0).getName());
        Assertions.assertEquals("Alex", gameService.getPlayers().get(1).getName());
        Assertions.assertEquals("Anna", gameService.getPlayers().get(2).getName());
        Assertions.assertEquals("Alice", gameService.getPlayers().get(3).getName());

        HBox playerContainer = lookup("#playerContainer").queryAs(HBox.class);
        ObservableList<Node> children = playerContainer.getChildren();

        // Check if the names of the players are in the dynamically created table
        for (int i = 0; i < children.size(); i++) {
            Node node = children.get(i);
            if (node instanceof Label playerLabel) {
                String playerName = gameService.getPlayers().get(i).getName();
                Assertions.assertEquals(playerName, playerLabel.getText());
            }
        }
        sleep(1000);
        clickOn("#leaveButton");
    }

    @Test
    void gamePlayTwoPlayersWinTest() {
        clickOn("#playerOneNameTextField");
        write("Andrew");
        clickOn("#playerTwoNameTextField");
        write("Alex");
        clickOn("#startButton");

        gameService = app.getGameService();

        Assertions.assertEquals(2, gameService.getPlayers().size());
        Assertions.assertEquals("Andrew", gameService.getPlayers().get(0).getName());
        Assertions.assertEquals("Alex", gameService.getPlayers().get(1).getName());

        HBox playerContainer = lookup("#playerContainer").queryAs(HBox.class);
        ObservableList<Node> children = playerContainer.getChildren();
        for (int i = 0; i < children.size(); i++) {
            Node node = children.get(i);
            if (node instanceof Label playerLabel) {
                String playerName = gameService.getPlayers().get(i).getName();
                Assertions.assertEquals(playerName, playerLabel.getText());
            }
        }
        sleep(1000);

        Set<Node> twoSet = lookup("#twoPane").queryAll();
        List<Node> twoSetList = new ArrayList<>(twoSet);
        Set<Node> threeSet = lookup("#threePane").queryAll();
        List<Node> threeSetList = new ArrayList<>(threeSet);
        Set<Node> threeKindSet = lookup("#threeKindPane").queryAll();
        List<Node> threeKindSetList = new ArrayList<>(threeKindSet);
        Set<Node> yahtzeeSet = lookup("#yahtzeePane").queryAll();
        List<Node> yahtzeeSetList = new ArrayList<>(yahtzeeSet);
        Set<Node> bigPaneSet = lookup("#bigPane").queryAll();
        List<Node> bigPaneSetList = new ArrayList<>(bigPaneSet);
        Set<Node> fivePaneSet = lookup("#fivePane").queryAll();
        List<Node> fivePaneSetList = new ArrayList<>(fivePaneSet);
        Set<Node> fourKindPaneSet = lookup("#fourKindPane").queryAll();
        List<Node> fourKindPaneSetList = new ArrayList<>(fourKindPaneSet);
        Set<Node> onePaneSet = lookup("#onePane").queryAll();
        List<Node> onePaneSetList = new ArrayList<>(onePaneSet);
        Set<Node> smallPaneSet = lookup("#smallPane").queryAll();
        List<Node> smallPaneSetList = new ArrayList<>(smallPaneSet);
        Set<Node> chancePaneSet = lookup("#chancePane").queryAll();
        List<Node> chancePaneSetList = new ArrayList<>(chancePaneSet);
        Set<Node> sixPaneSet = lookup("#sixPane").queryAll();
        List<Node> sixPaneSetList = new ArrayList<>(sixPaneSet);
        Set<Node> fourPaneSet = lookup("#fourPane").queryAll();
        List<Node> fourPaneSetList = new ArrayList<>(fourPaneSet);
        Set<Node> fullHousePaneSet = lookup("#fullHousePane").queryAll();
        List<Node> fullHousePaneSetList = new ArrayList<>(fullHousePaneSet);

        // 1
        clickOn(Constants.getRollButton());
        clickOn(fivePaneSetList.getFirst());
        Assertions.assertEquals(10, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 2
        clickOn(twoSetList.get(1));
        Assertions.assertEquals(6, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 3
        clickOn(threeSetList.getFirst());
        Assertions.assertEquals(19, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 4
        clickOn(Constants.D2);
        clickOn(Constants.D3);
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());
        clickOn(chancePaneSetList.get(1));
        Assertions.assertEquals(21, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 5
        clickOn(Constants.D3);
        clickOn(Constants.getRollButton());
        clickOn(onePaneSetList.get(1));
        Assertions.assertEquals(22, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 6
        clickOn(onePaneSetList.get(2));
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 7
        clickOn(twoSetList.getFirst());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 8
        clickOn(Constants.D3);
        clickOn(Constants.D1);
        clickOn(Constants.getRollButton());
        clickOn(Constants.D5);
        clickOn(Constants.getRollButton());
        clickOn(fourPaneSetList.get(1));
        Assertions.assertEquals(40, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 9
        clickOn(chancePaneSetList.getFirst());
        Assertions.assertEquals(41, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 10
        clickOn(Constants.D4);
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());
        clickOn(fourKindPaneSetList.get(1));
        Assertions.assertEquals(40, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 11
        clickOn(threeKindSetList.getFirst());
        Assertions.assertEquals(41, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 12
        clickOn(Constants.D5);
        clickOn(Constants.D2);
        clickOn(Constants.D4);
        clickOn(Constants.getRollButton());
        clickOn(Constants.D3);
        clickOn(Constants.getRollButton());
        clickOn(fivePaneSetList.get(1));
        Assertions.assertEquals(60, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 13
        clickOn(Constants.D2);
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());
        clickOn(sixPaneSetList.getFirst());
        Assertions.assertEquals(59, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 14
        clickOn(Constants.D3);
        clickOn(Constants.getRollButton());
        clickOn(Constants.D1);
        clickOn(Constants.getRollButton());
        clickOn(fullHousePaneSetList.get(1));
        Assertions.assertEquals(60, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 15
        clickOn(Constants.D5);
        clickOn(Constants.D2);
        clickOn(Constants.D1);
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());
        clickOn(fourPaneSetList.getFirst());
        Assertions.assertEquals(75, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 16
        clickOn(Constants.D2);
        clickOn(Constants.getRollButton());
        clickOn(Constants.D1);
        clickOn(Constants.getRollButton());
        clickOn(smallPaneSetList.get(1));
        Assertions.assertEquals(60, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 17
        clickOn(yahtzeeSetList.getFirst());
        Assertions.assertEquals(75, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 18
        clickOn(Constants.D2);
        clickOn(Constants.D4);
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());
        clickOn(threeSetList.get(1));
        Assertions.assertEquals(69, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 19
        clickOn(smallPaneSetList.getFirst());
        Assertions.assertEquals(75, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 20
        clickOn(Constants.getRollButton());
        clickOn(Constants.D4);
        clickOn(Constants.D1);
        clickOn(Constants.getRollButton());
        clickOn(bigPaneSetList.get(1));
        Assertions.assertEquals(69, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 21
        clickOn(fullHousePaneSetList.getFirst());
        Assertions.assertEquals(75, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 22
        clickOn(Constants.D4);
        clickOn(Constants.D1);
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());
        clickOn(sixPaneSetList.get(1));
        Assertions.assertEquals(122, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 23
        clickOn(fourKindPaneSetList.getFirst());
        Assertions.assertEquals(75, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 24
        clickOn(yahtzeeSetList.get(1));
        Assertions.assertEquals(122, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 25
        clickOn(bigPaneSetList.getFirst());
        Assertions.assertEquals(75, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 26
        clickOn(threeKindSetList.get(1));
        Assertions.assertEquals(122, gameService.getPlayers().get(1).getPoints());
        sleep(3000);
        clickOn("#backToStartButton");
        Assertions.assertEquals(1, gameService.getPlayers().get(1).getWins());
        Assertions.assertEquals(1, gameService.getPlayers().getFirst().getLosses());
        Assertions.assertEquals(75, gameService.getPlayers().getFirst().getPoints());
        Assertions.assertEquals(122, gameService.getPlayers().get(1).getPoints());
        Assertions.assertEquals(75, gameService.getPlayers().getFirst().getBestScore());
        Assertions.assertEquals(122, gameService.getPlayers().get(1).getBestScore());


    }

    @Test
    void gamePlayTwoPlayersDrawTest() {
        clickOn("#playerOneNameTextField");
        write("Pimpi");
        clickOn("#playerTwoNameTextField");
        write("Pimpi");
        clickOn("#startButton");
        gameService = app.getGameService();

        Set<Node> twoSet = lookup("#twoPane").queryAll();
        List<Node> twoSetList = new ArrayList<>(twoSet);
        Set<Node> threeSet = lookup("#threePane").queryAll();
        List<Node> threeSetList = new ArrayList<>(threeSet);
        Set<Node> threeKindSet = lookup("#threeKindPane").queryAll();
        List<Node> threeKindSetList = new ArrayList<>(threeKindSet);
        Set<Node> yahtzeeSet = lookup("#yahtzeePane").queryAll();
        List<Node> yahtzeeSetList = new ArrayList<>(yahtzeeSet);
        Set<Node> bigPaneSet = lookup("#bigPane").queryAll();
        List<Node> bigPaneSetList = new ArrayList<>(bigPaneSet);
        Set<Node> fivePaneSet = lookup("#fivePane").queryAll();
        List<Node> fivePaneSetList = new ArrayList<>(fivePaneSet);
        Set<Node> fourKindPaneSet = lookup("#fourKindPane").queryAll();
        List<Node> fourKindPaneSetList = new ArrayList<>(fourKindPaneSet);
        Set<Node> onePaneSet = lookup("#onePane").queryAll();
        List<Node> onePaneSetList = new ArrayList<>(onePaneSet);
        Set<Node> smallPaneSet = lookup("#smallPane").queryAll();
        List<Node> smallPaneSetList = new ArrayList<>(smallPaneSet);
        Set<Node> chancePaneSet = lookup("#chancePane").queryAll();
        List<Node> chancePaneSetList = new ArrayList<>(chancePaneSet);
        Set<Node> sixPaneSet = lookup("#sixPane").queryAll();
        List<Node> sixPaneSetList = new ArrayList<>(sixPaneSet);
        Set<Node> fourPaneSet = lookup("#fourPane").queryAll();
        List<Node> fourPaneSetList = new ArrayList<>(fourPaneSet);
        Set<Node> fullHousePaneSet = lookup("#fullHousePane").queryAll();
        List<Node> fullHousePaneSetList = new ArrayList<>(fullHousePaneSet);

        // 1
        clickOn(Constants.getRollButton());
        clickOn(onePaneSetList.get(1));
        Assertions.assertEquals(0, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 2
        clickOn(chancePaneSetList.get(1));
        Assertions.assertEquals(18, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 3
        clickOn(fourPaneSetList.getFirst());
        Assertions.assertEquals(0, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 4
        clickOn(fourPaneSetList.get(1));
        Assertions.assertEquals(18, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());


        // 5
        clickOn(chancePaneSetList.getFirst());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 6
        clickOn(sixPaneSetList.get(1));
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 7
        clickOn(threeKindSetList.getFirst());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 8
        clickOn(twoSetList.get(1));
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 9
        clickOn(fivePaneSetList.getFirst());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 10
        clickOn(threeKindSetList.get(1));
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 11
        clickOn(sixPaneSetList.getFirst());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 12
        clickOn(threeSetList.get(1));
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 13
        clickOn(threeSetList.getFirst());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 14
        clickOn(fivePaneSetList.get(1));
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 15
        clickOn(smallPaneSetList.getFirst());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 16
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());
        clickOn(onePaneSetList.get(2));
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 17
        clickOn(twoSetList.getFirst());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 18
        clickOn(smallPaneSetList.get(1));
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 19
        clickOn(fullHousePaneSetList.getFirst());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 20
        clickOn(fullHousePaneSetList.get(1));
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 21
        clickOn(fourKindPaneSetList.getFirst());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 22
        clickOn(fourKindPaneSetList.get(1));
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 23
        clickOn(bigPaneSetList.getFirst());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 24
        clickOn(bigPaneSetList.get(1));
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 25
        clickOn(yahtzeeSetList.getFirst());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getPoints());
        clickOn(Constants.getRollButton());
        clickOn(Constants.getRollButton());

        // 26
        clickOn(yahtzeeSetList.get(1));
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getPoints());
        sleep(5000);
        clickOn("#backToStartButton");
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getPoints());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getPoints());
        Assertions.assertEquals(24, gameService.getPlayers().get(1).getBestScore());
        Assertions.assertEquals(24, gameService.getPlayers().getFirst().getBestScore());
        Assertions.assertEquals(0, gameService.getPlayers().get(1).getWins());
        Assertions.assertEquals(0, gameService.getPlayers().get(1).getLosses());
        Assertions.assertEquals(0, gameService.getPlayers().getFirst().getWins());
        Assertions.assertEquals(0, gameService.getPlayers().getFirst().getLosses());

        // Forced draw - proceed to start menu

    }


    public void sleep(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


}
