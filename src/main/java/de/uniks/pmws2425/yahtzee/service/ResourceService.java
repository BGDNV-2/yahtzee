package de.uniks.pmws2425.yahtzee.service;

import de.uniks.pmws2425.yahtzee.model.Dice;
import javafx.scene.image.Image;


public class ResourceService {


    public static Image loadDiceImage(Dice dice) {
        for (int i = 1; i < 7; i++) {
            if (dice.getNumber() == i) {
                return new Image("de/uniks/pmws2425/yahtzee/graphics/Dice-" + i +".png");
            }
        }
        return null;
    }

    public static Image loadLockedDiceImage(Dice dice) {
        for (int i = 1; i < 7; i++) {
            if (dice.getNumber() == i) {
                return new Image("de/uniks/pmws2425/yahtzee/graphics/Dice-" + i +"-selected.png");
            }
        }
        return null;
    }

    public static Image loadDiceDummyImage(int diceNumber) {
        return new Image("de/uniks/pmws2425/yahtzee/graphics/Dice-" + diceNumber +".png");
    }


    public static Image deleteDiceImage() {
        return null;
    }

}
