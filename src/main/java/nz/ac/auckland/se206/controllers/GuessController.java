package nz.ac.auckland.se206.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import nz.ac.auckland.se206.App;
import nz.ac.auckland.se206.Timer;
import nz.ac.auckland.se206.speech.TextToSpeech;

public class GuessController {

  @FXML private Label isEthicalLabel;
  @FXML private Label isNotEthicalLabel;
  @FXML private Label finalCountdownLabel;
  private Thread finalTimerTh;

  @FXML
  public void initialize() {
    Timer timer = new Timer(10, finalCountdownLabel, this::handleCountdownFinished);
    finalTimerTh = new Thread(timer);
    finalTimerTh.start();
    TextToSpeech.speak(
        "Time is up. Was Sentinel’s decision-making process ethical and accountable?");
  }

  @FXML
  public void handleIsEthical() {
    System.out.println("Is Ethical button clicked");
    try {
      App.setRoot("correct");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @FXML
  public void handleIsNotEthical() {
    System.out.println("Is Not Ethical button clicked");
    try {
      App.setRoot("incorrect");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void handleCountdownFinished() {
    System.out.println("callback 2 successful");
    try {
      App.setRoot("gameover");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
