package nz.ac.auckland.se206.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.Rectangle;
import nz.ac.auckland.se206.AiManager;
import nz.ac.auckland.se206.App;
import nz.ac.auckland.se206.ChatManager;
import nz.ac.auckland.se206.TimerManager;

public class AucklandFlashbackController {
  @FXML private TextArea area;
  @FXML private TextField chat;
  private String input;
  @FXML private Rectangle buildingToPickUp;
  private double offsetX, offsetY;
  @FXML private Label timerLabel;

  public void initialize() {
    TimerManager.addLabel(timerLabel);
  }

  public void handleTextSubmitted() {
    System.out.println("submitted");
    input = chat.getText();
    area.appendText("You: " + input + "\n\n");
    chat.clear();
    ChatManager ai = new ChatManager(area, chat, AiManager.defendant);
    Thread aiThread = new Thread(ai);
    ai.setInput("Auckland Flashback: " + input);
    aiThread.start();
  }

  public void handleBack() {
    System.out.println("Back to courtroom");
    try {
      App.setRoot("defendantFlashback");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @FXML
  private void handleMousePressed(MouseEvent event) {
    offsetX = event.getSceneX() - buildingToPickUp.getLayoutX();
    offsetY = event.getSceneY() - buildingToPickUp.getLayoutY();
  }

  @FXML
  private void handleMouseDragged(MouseEvent event) {
    buildingToPickUp.setLayoutX(event.getSceneX() - offsetX);
    buildingToPickUp.setLayoutY(event.getSceneY() - offsetY);
  }
}
