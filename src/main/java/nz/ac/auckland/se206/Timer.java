package nz.ac.auckland.se206;

import java.util.ArrayList;
import java.util.List;
import javafx.application.Platform;
import javafx.scene.control.Label;

public class Timer implements Runnable {
  private List<Label> labels = new ArrayList<>();

  private final Runnable onFinish;
  private int count;

  public Timer(int time, Label timerLabel, Runnable onFinish) {
    this.labels.add(timerLabel);
    this.count = time;
    this.onFinish = onFinish;
  }

  public Timer(int time, Runnable onFinish) {
    this.count = time;
    this.onFinish = onFinish;
  }

  public void run() {
    if (!labels.isEmpty()) {
      updateLabels();
    }
    while (count > 0) {
      try {
        Thread.sleep(1000);
      } catch (InterruptedException e) {
        System.out.println("couldnt sleep timer thread");
      }
      count--;
      if (!labels.isEmpty()) {
        updateLabels();
      }
    }
    System.out.println("Timer is finished");

    Platform.runLater(onFinish);
  }

  public void addLabel(Label lbl) {
    labels.add(lbl);
  }

  private void updateLabels() {
    Platform.runLater(
        () -> {
          for (Label label : labels) {
            label.setText(Integer.toString(count));
          }
        });
  }
}
