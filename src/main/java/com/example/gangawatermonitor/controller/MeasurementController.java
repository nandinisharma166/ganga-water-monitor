package com.example.gangawatermonitor.controller;

import com.example.gangawatermonitor.model.Measurement;
import com.example.gangawatermonitor.service.MeasurementService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class MeasurementController {

    private final MeasurementService measurementService;

    public MeasurementController(MeasurementService measurementService) {
        this.measurementService = measurementService;
    }

    @PostMapping("/measurements")
    public Measurement addMeasurement(@RequestBody Measurement measurement){
        return measurementService.addMeasurement(measurement);
    }

    @GetMapping("/measurements")
    public List<Measurement> getMeasurements(@RequestParam String siteId, @RequestParam int days){
        return measurementService.getMeasurements(siteId, days);
    }
}
