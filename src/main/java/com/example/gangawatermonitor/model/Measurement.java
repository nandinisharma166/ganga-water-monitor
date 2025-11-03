package com.example.gangawatermonitor.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;

@Document(collection = "measurements")
public class Measurement {

    @Id
    private String id;   // <-- MongoDB ka unique ID

    private String siteId;
    private LocalDate timestamp;
    @JsonProperty("do")
    private double DO;

    @JsonProperty("bod")
    private double BOD;

    private double nitrate;
    private int fecalColiform;

    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getSiteId() { return siteId; }
    public void setSiteId(String siteId) { this.siteId = siteId; }

    public LocalDate getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDate timestamp) { this.timestamp = timestamp; }

    public double getDO() { return DO; }
    public void setDO(double DO) { this.DO = DO; }

    public double getBOD() { return BOD; }
    public void setBOD(double BOD) { this.BOD = BOD; }

    public double getNitrate() { return nitrate; }
    public void setNitrate(double nitrate) { this.nitrate = nitrate; }

    public int getFecalColiform() { return fecalColiform; }
    public void setFecalColiform(int fecalColiform) { this.fecalColiform = fecalColiform; }
}
