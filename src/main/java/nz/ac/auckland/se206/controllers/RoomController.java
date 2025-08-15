package nz.ac.auckland.se206.controllers;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.Rectangle;
import nz.ac.auckland.se206.AiManager;
import nz.ac.auckland.se206.App;
import nz.ac.auckland.se206.Timer;
import nz.ac.auckland.se206.TimerManager;
import nz.ac.auckland.se206.speech.TextToSpeech;

/**
 * Controller class for the room view. Handles user interactions within the room where the user can
 * chat with customers and guess their profession.
 */
public class RoomController {

  @FXML private Rectangle defendantBox;
  @FXML private Rectangle aiWitnessBox;
  @FXML private Rectangle humanWitnessBox;
  @FXML private Button makeGuessButton;
  @FXML private Label timerLabel;

  private static boolean isFirstTimeInit = true;

  /**
   * Initializes the room view. If it's the first time initialization, it will provide instructions
   * via text-to-speech.
   */
  @FXML
  public void initialize() {
    if (isFirstTimeInit) {
      new AiManager();
      isFirstTimeInit = false;

      Timer timer = new Timer(120, timerLabel, this::handleTimerFinished);
      new TimerManager(timer);
      TimerManager.addLabel(timerLabel);
    }
    TextToSpeech.speak(
        "You are here to determine whether Setinel was ethical in their decision making or not.");
  }

  /**
   * Handles key press events in the room view.
   *
   * @param event the key event triggered by pressing a key
   */
  @FXML
  public void onKeyPressed(KeyEvent event) {
    // Handle key press events
    System.out.println("Key pressed: " + event.getCode());
  }

  /**
   * Handles key release events in the room view.
   *
   * @param event the key event triggered by releasing a key
   */
  @FXML
  public void onKeyReleased(KeyEvent event) {
    // Handle key release events
    System.out.println("Key released: " + event.getCode());
  }

  @FXML
  public void clickOnDefendant(MouseEvent event) {
    System.out.println("Defendant clicked");
    try {
      App.setRoot("defendantFlashback");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @FXML
  public void clickOnAiWitness(MouseEvent event) {
    System.out.println("AI Witness clicked");
    try {
      App.setRoot("aiWitnessFlashback");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @FXML
  public void clickOnHumanWitness(MouseEvent event) {
    System.out.println("Human Witness clicked");
    try {
      App.setRoot("humanWitnessFlashback");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @FXML
  public void makeGuess(ActionEvent event) {
    System.out.println("Make guess button clicked");
    try {
      App.setRoot("makeGuess");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void handleTimerFinished() {
    System.out.println("callback successful");
    try {
      App.setRoot("makeGuess");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  /**
   * Handles mouse clicks on rectangles representing people in the room.
   *
   * @param event the mouse event triggered by clicking a rectangle
   * @throws IOException if there is an I/O error
   */

  /**
   * Handles the guess button click event.
   *
   * @param event the action event triggered by clicking the guess button
   * @throws IOException if there is an I/O error
   */
  @FXML
  private void handleGuessClick(ActionEvent event) throws IOException {}
}
