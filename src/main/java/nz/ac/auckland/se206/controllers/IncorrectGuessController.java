package nz.ac.auckland.se206.controllers;

import nz.ac.auckland.se206.App;
import nz.ac.auckland.se206.Timer;

public class IncorrectGuessController {

  public void initialize() {
    Timer timer = new Timer(5, this::onFinish);
    Thread th = new Thread(timer);
    th.start();
  }

  public void onFinish() {
    System.out.println("callback successful");
    try {
      App.setRoot("gameover");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
