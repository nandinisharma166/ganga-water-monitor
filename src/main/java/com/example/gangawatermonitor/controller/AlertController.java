//package com.example.gangawatermonitor.controller;
//
//import com.example.gangawatermonitor.service.AlertService;
//import com.example.gangawatermonitor.service.ForecastService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/alerts")
//public class AlertController {
//
//    @Autowired
//    private ForecastService forecastService;
//
//    @Autowired
//    private AlertService alertService;
//
//    @GetMapping("/forecast-alert")
//    public Map<String, Object> get3DayForecast(@RequestParam("siteId") String siteId) {
//        Map<String, List<Double>> forecast = forecastService.get3DayForecast(siteId);
//        List<String> alerts = alertService.generateAlerts(forecast);
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("forecast", forecast);
//        response.put("alerts", alerts);
//        return response;
//    }
//
//}
//
