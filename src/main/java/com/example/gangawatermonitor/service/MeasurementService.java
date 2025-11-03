package com.example.gangawatermonitor.service;

import com.example.gangawatermonitor.model.Measurement;
import com.example.gangawatermonitor.repository.MeasurementRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MeasurementService {

    private final MeasurementRepository measurementRepository;

    public MeasurementService(MeasurementRepository measurementRepository) {
        this.measurementRepository = measurementRepository;
    }


    public Measurement addMeasurement(Measurement measurement) {
        return measurementRepository.save(measurement);
    }

    public List<Measurement> getMeasurements(String siteId, int days) {
        LocalDate since = LocalDate.now().minusDays(days);
        return measurementRepository.findBySiteIdAndTimestampAfterOrderByTimestampAsc(siteId, since);
    }

//    public List<Measurement> getLast10DaysData() {
//        LocalDate since = LocalDate.now().minusDays(10);
//        return measurementRepository.findByTimestampAfterOrderByTimestampAsc(since);
//    }

}
