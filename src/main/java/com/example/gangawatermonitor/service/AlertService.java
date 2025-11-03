//package com.example.gangawatermonitor.service;
//
//import org.springframework.stereotype.Service;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//
// @Service
//public class AlertService {
//
//    private final double DO_THRESHOLD = 5.0;
//    private final double BOD_THRESHOLD = 3.0;
//    private final double NITRATE_THRESHOLD = 10.0;
//    private final double FC_THRESHOLD = 200.0;
//
//    // Generate alerts based on forecast
//    public List<String> generateAlerts(Map<String, List<Double>> forecastData) {
//        List<String> alerts = new ArrayList<>();
//        for (int i = 0; i < 3; i++) {
//            String day = "Day " + (i+1);
//            if(forecastData.get("DO").get(i) < DO_THRESHOLD)
//                alerts.add(day + ": DO too low");
//            if(forecastData.get("BOD").get(i) > BOD_THRESHOLD)
//                alerts.add(day + ": BOD too high");
//            if(forecastData.get("Nitrate").get(i) > NITRATE_THRESHOLD)
//                alerts.add(day + ": Nitrate too high");
//            if(forecastData.get("FecalColiform").get(i) > FC_THRESHOLD)
//                alerts.add(day + ": Fecal Coliform too high");
//        }
//        return alerts;
//    }
//}
//
