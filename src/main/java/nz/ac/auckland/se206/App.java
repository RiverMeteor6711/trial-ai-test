package nz.ac.auckland.se206;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * This is the entry point of the JavaFX application. This class initializes and runs the JavaFX
 * application.
 */
public class App extends Application {

  private static Map<String, Object> instanceMap = new HashMap<>();
  private static Map<String, Parent> rootMap = new HashMap<>();
  private static Scene scene;

  /**
   * The main method that launches the JavaFX application.
   *
   * @param args the command line arguments
   */
  public static void main(final String[] args) {
    launch();
  }

  /**
   * Sets the root of the scene to the specified FXML file.
   *
   * @param fxml the name of the FXML file (without extension)
   * @throws IOException if the FXML file is not found
   */
  public static void setRoot(String fxml) throws IOException {
    System.out.println("Attempting to load FXML: " + fxml);
    if (rootMap.containsKey(fxml)) {
      scene.setRoot(rootMap.get(fxml));
    } else {
      scene.setRoot(loadFxml(fxml));
    }
  }

  /**
   * Loads the FXML file and returns the associated node. The method expects that the file is
   * located in "src/main/resources/fxml".
   *
   * @param fxml the name of the FXML file (without extension)
   * @return the root node of the FXML file
   * @throws IOException if the FXML file is not found
   */
  private static Parent loadFxml(final String fxml) throws IOException {
    String resourcePath = "/fxml/" + fxml + ".fxml";
    var url = App.class.getResource(resourcePath);
    if (url == null) {
      throw new IOException("Cannot find FXML file: " + resourcePath);
    }
    FXMLLoader loader = new FXMLLoader(url);
    Parent root = loader.load();
    Object controller = loader.getController();
    rootMap.put(fxml, root);
    instanceMap.put(fxml, controller);
    return root;
  }

  /**
   * Opens the chat view and sets the profession in the chat controller.
   *
   * @param event the mouse event that triggered the method
   * @param profession the profession to set in the chat controller
   * @throws IOException if the FXML file is not found
   */

  /**
   * This method is invoked when the application starts. It loads and shows the "room" scene.
   *
   * @param stage the primary stage of the application
   * @throws IOException if the "src/main/resources/fxml/room.fxml" file is not found
   */
  @Override
  public void start(final Stage stage) throws IOException {
    Parent root = loadFxml("courtroom");
    scene = new Scene(root);
    stage.setScene(scene);
    stage.show();
    root.requestFocus();
  }

  public static void restart() {
    instanceMap.clear();
    rootMap.clear();
    Platform.runLater(
        () -> {
          try {
            Stage primaryStage = (Stage) scene.getWindow();
            primaryStage.close(); // Close the current stage
            new App().start(new Stage()); // Start a new instance of the application
          } catch (Exception e) {
            e.printStackTrace();
          }
        });
  }

  public static void addInstance(String name, Object instance, Parent root) {
    instanceMap.put(name, instance);
    rootMap.put(name, root);
  }

  public static Object getInstance(String name) throws Exception {
    if (instanceMap.get(name) == null) {
      throw new Exception("instance does not exist");
    }
    return instanceMap.get(name);
  }
}
