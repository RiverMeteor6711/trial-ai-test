package nz.ac.auckland.se206.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import nz.ac.auckland.se206.AiManager;
import nz.ac.auckland.se206.App;
import nz.ac.auckland.se206.ChatManager;
import nz.ac.auckland.se206.TimerManager;

public class ParliamentBuildingController {
  @FXML private TextArea area;
  @FXML private TextField chat;
  private String input;
  @FXML private Label timerLabel;

  public void initialize() {
    TimerManager.addLabel(timerLabel);
  }

  public void handleSubmitted() {
    System.out.println("submitted");
    input = chat.getText();
    area.appendText("You: " + input + "\n\n");
    chat.clear();
    ChatManager ai = new ChatManager(area, chat, AiManager.defendant);
    Thread aiThread = new Thread(ai);
    ai.setInput("Inside parliament in defendant flashback: " + input);
    aiThread.start();
  }

  public void handleBack() {
    System.out.println("Back to courtroom");
    try {
      App.setRoot("aucklandFlashback");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
