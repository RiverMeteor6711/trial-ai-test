package nz.ac.auckland.se206.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import nz.ac.auckland.se206.AiManager;
import nz.ac.auckland.se206.App;
import nz.ac.auckland.se206.ChatManager;
import nz.ac.auckland.se206.TimerManager;

public class WellingtonFlashbackController {
  @FXML private TextArea area;
  @FXML private TextField chat;
  @FXML private Button backButton;
  private String input;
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
    ai.setInput("Wellington Flashback: " + input);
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

  public void handleDoorClicked() {
    System.out.println("door clicked");
    try {
      App.setRoot("parliament");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
