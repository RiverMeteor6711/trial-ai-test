package nz.ac.auckland.se206;

import javafx.scene.control.Label;

public class TimerManager {

  public static Label timerLbl;
  private static Timer timer;

  public TimerManager(Timer timer) {
    TimerManager.timer = timer;
    Thread th = new Thread(timer);
    th.start();
  }

  public static void addLabel(Label lbl) {
    timer.addLabel(lbl);
  }
}
