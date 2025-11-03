package com.example.gangawatermonitor.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection="sites")
public class Site {
    @Id
    private String id;
    private String name;
    private double latitude;
    private double longitude;
    private Threshold thresholds;

    // getters and setters

    public static class Threshold {
        private double DO;
        private double BOD;
        private double nitrate;
        private int fecalColiform;
        // getters and setters
    }
}
