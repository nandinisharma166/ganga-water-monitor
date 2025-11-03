package com.example.gangawatermonitor.repository;

import com.example.gangawatermonitor.model.Measurement;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.time.LocalDate;
import java.util.List;


public interface MeasurementRepository extends MongoRepository<Measurement, String> {

    List<Measurement> findByTimestampAfterOrderByTimestampAsc(LocalDate date);
    List<Measurement> findBySiteIdAndTimestampAfterOrderByTimestampAsc(String siteId, LocalDate after);
}

