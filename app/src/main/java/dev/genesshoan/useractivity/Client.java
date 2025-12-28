package dev.genesshoan.useractivity;

import java.util.List;
import java.net.URI;
import java.net.http.*;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

class Client {
  private static String URL = "https://api.github.com/users/<username>/events";

  private static List<Event> getUserRecentActivity(HttpClient client, String username) {
    URI uri = URI.create(URL.replace("<username>", username.trim()));

    HttpRequest request = HttpRequest.newBuilder()
        .uri(uri)
        .GET()
        .header("Accept", "application/vnd.github+json")
        .header("User-Agent", "Java-HttpClient")
        .build();

    try {
      HttpResponse<String> response = client.send(
          request,
          HttpResponse.BodyHandlers.ofString());

      if (response.statusCode() != 200) {
        throw new RuntimeException("Github api error: " + response.statusCode());
      }

      return new Gson().fromJson(
          response.body(),
          new TypeToken<List<Event>>() {
          }.getType());
    } catch (Exception e) {
      throw new RuntimeException("Cannot access github api: ", e);
    }
  }

  public static void main(String[] args) {
    HttpClient client = HttpClient.newHttpClient();

    if (args.length == 0) {
      System.out.println("Usage: java Client <github-username>");
      return;
    }

    if (!args[0].trim().matches("^[a-zA-Z0-9]+(-[a-zA-Z0-9]+)*$")) {
      System.out.println("Error: A GitHub username only can containt letters, digits, and hyphens");
      return;
    }

    try {
      System.out.println("Ouput:");
      getUserRecentActivity(client, args[0])
          .forEach(System.out::println);
    } catch (RuntimeException e) {
      System.out.println(e);
    }
  }
}
