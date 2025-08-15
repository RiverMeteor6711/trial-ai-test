package nz.ac.auckland.se206.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import nz.ac.auckland.se206.TimerManager;

public class AucklandBuildingController {
  @FXML private Label timerLabel;

  public void initialize() {
    TimerManager.addLabel(timerLabel);
  }
}
