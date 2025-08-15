package nz.ac.auckland.se206;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import nz.ac.auckland.apiproxy.chat.openai.ChatCompletionRequest;
import nz.ac.auckland.apiproxy.chat.openai.ChatCompletionRequest.Model;
import nz.ac.auckland.apiproxy.chat.openai.ChatMessage;
import nz.ac.auckland.apiproxy.config.ApiProxyConfig;
import nz.ac.auckland.apiproxy.exceptions.ApiProxyException;

public class AiManager {
  public static ChatCompletionRequest defendant;
  public static ChatCompletionRequest aiWitness;
  public static ChatCompletionRequest humanWitness;

  public AiManager() {
    try {
      ApiProxyConfig config = ApiProxyConfig.readConfig();
      defendant =
          new ChatCompletionRequest(config)
              .setN(1)
              .setTemperature(0.6)
              .setTopP(0.5)
              .setModel(Model.GPT_4o_MINI)
              .setMaxTokens(100);
      defendant.addMessage(new ChatMessage("system", getSystemPrompt("defendant")));
      System.out.println("successful");
    } catch (ApiProxyException e) {
      e.printStackTrace();
    }
    try {
      ApiProxyConfig config = ApiProxyConfig.readConfig();
      aiWitness =
          new ChatCompletionRequest(config)
              .setN(1)
              .setTemperature(0.2)
              .setTopP(0.5)
              .setModel(Model.GPT_4o_MINI)
              .setMaxTokens(100);
      aiWitness.addMessage(new ChatMessage("system", getSystemPrompt("aiWitness")));
      System.out.println("successfull");
    } catch (ApiProxyException e) {
      e.printStackTrace();
    }
    try {
      ApiProxyConfig config = ApiProxyConfig.readConfig();
      humanWitness =
          new ChatCompletionRequest(config)
              .setN(1)
              .setTemperature(1.5)
              .setTopP(0.5)
              .setModel(Model.GPT_4o_MINI)
              .setMaxTokens(100);
      humanWitness.addMessage(new ChatMessage("system", getSystemPrompt("humanWitness")));
      System.out.println("successfull");
    } catch (ApiProxyException e) {
      e.printStackTrace();
    }
  }

  private String getSystemPrompt(String type) {
    try {
      return Files.readString(Path.of("src/main/resources/prompts/" + type + ".txt"));
    } catch (IOException e) {
      e.printStackTrace();
      return "Error reading file.";
    }
  }
}
