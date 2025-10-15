package com.example.smartparkingcph.controller;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")  // ✅ sets the base path for this controller
public class TestController {

    private final String API_KEY = "AIzaSyDHGsbFdbh4bpuWHL7wnI_w1WtvvH19xBQ"; // replace with your Google Places API key
    private final String PLACE_ID = "ChIJLU7jZClu5kcR4PcOOO6p3I0";
    @GetMapping("/google-place")
    public String getGooglePlace() {
        String url = "https://places.googleapis.com/v1/places/" + PLACE_ID;

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Goog-Api-Key", API_KEY);
        headers.set("X-Goog-FieldMask", "*");
        headers.set("Content-Type", "application/json");

        HttpEntity<String> entity = new HttpEntity<>(headers);
        RestTemplate restTemplate = new RestTemplate();

        try {
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
            System.out.println(response.getBody());
            return response.getBody();
        } catch (Exception e) {
            e.printStackTrace();
            return "Error calling Google Places API: " + e.getMessage();
        }
    }


    @GetMapping("/test")
    public String testConnection() {
        return "✅ Smart Parking CPH API is running!";
    }
}
