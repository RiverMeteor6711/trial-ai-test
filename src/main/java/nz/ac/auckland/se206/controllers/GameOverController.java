package nz.ac.auckland.se206.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import nz.ac.auckland.se206.App;
import nz.ac.auckland.se206.Timer;

public class GameOverController {
  @FXML Button playAgain;
  @FXML Label secondsCountdownLabel;
  Timer timer;
  private boolean restart = false;

  public void initialize() {
    timer = new Timer(3, secondsCountdownLabel, this::closeApp);
    Thread th = new Thread(timer);
    th.start();
  }

  private void closeApp() {
    if (!restart) {
      System.exit(0);
    }
  }

  @FXML
  public void handlePlayAgain() {
    System.out.println("Playing again");
    restart = true;
    App.restart();
  }
}
