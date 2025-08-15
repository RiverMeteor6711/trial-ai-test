package nz.ac.auckland.se206.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import nz.ac.auckland.se206.AiManager;
import nz.ac.auckland.se206.App;
import nz.ac.auckland.se206.ChatManager;
import nz.ac.auckland.se206.TimerManager;
import nz.ac.auckland.se206.speech.TextToSpeech;

public class DunedinFlashbackController {
  @FXML private TextArea area;
  @FXML private TextField chat;
  private String input;
  @FXML private Label timerLabel;

  public void initialize() {
    TimerManager.addLabel(timerLabel);
    TextToSpeech.speak("Wow. ahhhhhhhhhhhh");
  }

  public void handleSubmitted() {
    System.out.println("submitted");
    input = chat.getText();
    area.appendText("You: " + input + "\n\n");
    chat.clear();
    ChatManager ai = new ChatManager(area, chat, AiManager.defendant);
    Thread aiThread = new Thread(ai);
    ai.setInput("Dunedin Flashback: " + input);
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
  public void handleDrag(MouseEvent event) {
    System.out.println("dragged");
    try {
      App.setRoot("dunedinTsunami");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
