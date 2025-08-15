package nz.ac.auckland.se206;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

public abstract class ReloadableController {

  @FXML private Node root; // The root element from your FXML

  @FXML
  private void initialize() {
    // Attach listener to run when scene is shown
    root.sceneProperty()
        .addListener(
            (obsScene, oldScene, newScene) -> {
              if (newScene != null) {
                newScene
                    .windowProperty()
                    .addListener(
                        (obsWin, oldWin, newWin) -> {
                          if (newWin != null) {
                            ((Stage) newWin).setOnShown(e -> onLoadEveryTime());
                          }
                        });
              }
            });
  }

  /** This is called EVERY time the scene is shown. */
  protected abstract void onLoadEveryTime();
}
