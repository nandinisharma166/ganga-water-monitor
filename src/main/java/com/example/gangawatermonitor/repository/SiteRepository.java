package com.example.gangawatermonitor.repository;

import com.example.gangawatermonitor.model.Site;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SiteRepository extends MongoRepository<Site, String> {}
