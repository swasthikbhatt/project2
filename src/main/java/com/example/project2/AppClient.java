package com.example.project2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Component
public class AppClient
{
    @Value("${server.port:8081}")
    private int port;

    private final HttpClient client = HttpClient.newHttpClient();

    public void callApi(int requestNumber)
    {
        try
        {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:" + port + "/cat"))
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("Request -> " + requestNumber);
            System.out.println("Status: " + response.statusCode());
            System.out.println("Response: " + response.body());

        }
        catch (IOException e)
        {
            System.out.println("HTTP communication error: " + e.getMessage());

        }
        catch (InterruptedException e)
        {
            Thread.currentThread().interrupt();
            System.out.println("Request interrupted: " + e.getMessage());
        }
    }
}