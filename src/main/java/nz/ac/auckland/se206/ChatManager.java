package nz.ac.auckland.se206;

import java.util.HashMap;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import nz.ac.auckland.apiproxy.chat.openai.ChatCompletionRequest;
import nz.ac.auckland.apiproxy.chat.openai.ChatCompletionResult;
import nz.ac.auckland.apiproxy.chat.openai.ChatMessage;
import nz.ac.auckland.apiproxy.chat.openai.Choice;
import nz.ac.auckland.apiproxy.exceptions.ApiProxyException;

public class ChatManager implements Runnable {

  @FXML private TextArea area;
  @FXML private TextField chat;
  private ChatCompletionRequest chatCompletionRequest;
  private String input;
  private HashMap<String, ChatCompletionRequest> ais = new HashMap<>();
  private String role;

  public ChatManager(TextArea area, TextField chat, ChatCompletionRequest type) {
    this.area = area;
    this.chat = chat;
    this.chatCompletionRequest = type;
    this.role = "user";
    if (type != AiManager.aiWitness) {
      ais.put("ai witness", AiManager.aiWitness);
    }
    if (type != AiManager.humanWitness) {
      ais.put("human witness", AiManager.humanWitness);
    }
    if (type != AiManager.defendant) {
      ais.put("defendant", AiManager.defendant);
    }
  }

  public ChatManager(String input, String aiGoingTo, ChatCompletionRequest ai) {
    this.role = aiGoingTo;
    this.input = input;
  }

  public void run() {
    try {

      broadcast();

      runGpt(new ChatMessage(role, input));

    } catch (ApiProxyException e) {
      e.printStackTrace();
    }
  }

  public ChatMessage broadcast() {
    System.out.println("broadcast");
    for (String role : ais.keySet()) {
      ais.get(role).addMessage(new ChatMessage("system", "Role: " + role + input));
      try {
        ChatCompletionResult chatCompletionResult = ais.get(role).execute();
        Choice result = chatCompletionResult.getChoices().iterator().next();
        chatCompletionRequest.addMessage(result.getChatMessage());
        return result.getChatMessage();
      } catch (ApiProxyException e) {
        e.printStackTrace();
        return null;
      }
    }
    return null;
  }

  private ChatMessage runGpt(ChatMessage msg) throws ApiProxyException {
    chatCompletionRequest.addMessage(msg);
    try {
      ChatCompletionResult chatCompletionResult = chatCompletionRequest.execute();
      Choice result = chatCompletionResult.getChoices().iterator().next();
      chatCompletionRequest.addMessage(result.getChatMessage());
      appendChatMessage(result.getChatMessage());
      return result.getChatMessage();
    } catch (ApiProxyException e) {
      e.printStackTrace();
      return null;
    }
  }

  private void appendChatMessage(ChatMessage msg) {
    Platform.runLater(() -> area.appendText(role + ": " + msg.getContent() + "\n\n"));
  }

  public void setInput(String input) {
    this.input = input;
  }
}
