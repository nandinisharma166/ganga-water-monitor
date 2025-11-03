//package com.example.gangawatermonitor.service;
//
//import com.example.gangawatermonitor.model.Measurement;
//import com.example.gangawatermonitor.service.MeasurementService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@Service
//public class ForecastService {
//
//    @Autowired
//    private MeasurementService measurementsService;
//
//    /**
//     * Forecast next 3 days using simple moving average of last 3 days.
//     */
//    private List<Double> forecastNext3Days(List<Double> last10Days) {
//        List<Double> forecast = new ArrayList<>();
//        int n = last10Days.size();
//
//        for (int i = 0; i < 3; i++) {
//            // Simple moving average of last 3 days
//            double avg = (last10Days.get(n - 1) + last10Days.get(n - 2) + last10Days.get(n - 3)) / 3;
//            forecast.add(avg);
//            last10Days.add(avg); // Add forecast to list for next iteration
//            n++;
//        }
//
//        return forecast;
//    }
//
//    /**
//     * Get 3-day forecast for all parameters (DO, BOD, Nitrate, Fecal Coliform)
//     */
//    public Map<String, List<Double>> get3DayForecast() {
//        // Fetch last 10 days of measurements
//        List<Measurement> last10Days = measurementsService.getLast10DaysData();
//
//        // Extract each parameter into a list
//        List<Double> doList = last10Days.stream().map(Measurement::getDO).toList();
//        List<Double> bodList = last10Days.stream().map(Measurement::getBOD).toList();
//        List<Double> nitrateList = last10Days.stream().map(Measurement::getNitrate).toList();
//        List<Double> fcList = last10Days.stream()
//                .map(m -> (double) m.getFecalColiform())
//                .toList(); // Cast int to double
//
//        // Generate forecast for each parameter
//        Map<String, List<Double>> forecastData = new HashMap<>();
//        forecastData.put("DO", forecastNext3Days(new ArrayList<>(doList)));
//        forecastData.put("BOD", forecastNext3Days(new ArrayList<>(bodList)));
//        forecastData.put("Nitrate", forecastNext3Days(new ArrayList<>(nitrateList)));
//        forecastData.put("FecalColiform", forecastNext3Days(new ArrayList<>(fcList)));
//
//        return forecastData;
//    }
//}
