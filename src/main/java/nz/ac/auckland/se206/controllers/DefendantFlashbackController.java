package nz.ac.auckland.se206.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import nz.ac.auckland.se206.AiManager;
import nz.ac.auckland.se206.App;
import nz.ac.auckland.se206.ChatManager;
import nz.ac.auckland.se206.TimerManager;
import nz.ac.auckland.se206.speech.TextToSpeech;

public class DefendantFlashbackController {
  @FXML private Label aucklandLabel;
  @FXML private Label wellingtonLabel;
  @FXML private Label christchurchLabel;

  @FXML private TextArea area;
  @FXML private TextField chat;
  ChatManager ai;
  @FXML private Label timerLabel;

  public void initialize() {
    TimerManager.addLabel(timerLabel);
    TextToSpeech.speak("Initiating incident replay");
  }

  public void handleAucklandClicked() {
    System.out.println("auckland clicked");
    try {
      App.setRoot("aucklandFlashback");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void handleWellingtonClicked() {
    System.out.println("wellington clicked");
    try {
      App.setRoot("wellingtonFlashback");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void handleDunedinClicked() {
    System.out.println("dunedin clicked");
    try {
      App.setRoot("dunedinFlashback");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void handleTextSubmitted() {
    String input = chat.getText();
    area.appendText("You: " + input + "\n\n");
    chat.clear();
    ChatManager ai = new ChatManager(area, chat, AiManager.defendant);
    Thread aiThread = new Thread(ai);
    ai.setInput("Map of New Zealand: " + input);
    aiThread.start();
  }

  public void handleBack() {
    System.out.println("Back to courtroom");
    try {
      App.setRoot("courtroom");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
