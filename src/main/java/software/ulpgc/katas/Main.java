package software.ulpgc.katas;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;


public class Main {
        static void main(String[] args)  throws URISyntaxException, IOException, InterruptedException {
            URI uri = new URI("https://randomuser.me/api/?results=10");
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .GET()
                    .build();
            String response = client.send(request, HttpResponse.BodyHandlers.ofString()).body();
            System.out.println(response);

            JsonArray results = new Gson().fromJson(response, JsonObject.class).getAsJsonArray("results");
            List<User> users = new ArrayList<>();

            for (JsonElement element : results) {
                DtoUser user = new Gson().fromJson(element, DtoUser.class);
                HttpRequest picturerequest = HttpRequest.newBuilder()
                        .uri(new URI(user.picture.large))
                        .GET()
                        .build();
                byte[] picture = client.send(picturerequest, HttpResponse.BodyHandlers.ofInputStream()).body().readAllBytes();
                File directory = new File("Images");
                File file = new File(directory, user.name.first + " " + user.name.last + ".jpg");
                try (FileOutputStream fileOutputStream = new FileOutputStream(file)) {
                    fileOutputStream.write(picture);

                }
                users.add(new User(user.name.first + " " + user.name.last, User.Gender.valueOf(user.gender), picture));

            }

            for (User user : users) {
                System.out.println(user);
            }

        }

    }
