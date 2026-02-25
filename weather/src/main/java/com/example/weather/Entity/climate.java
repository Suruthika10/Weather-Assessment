package com.example.weather.Entity;
import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
@Entity
public class climate {
    //@Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long pressure;
    private int temperature;
    private int heatindexm;
    private int hum;
    private String condition;
    private int fog;
    private int hail;
    private int thundar;
    private int rain;
    private int snow;
    private int tornado;
    private int wdire;
    private int dewptm;
    private int precipm;
    private int vism;
    private int wdird;
    private int wspdm;
    private LocalDate date;
    private LocalDateTime createdAt = LocalDateTime.now();
    public long getPressure() {
        return pressure;
    }
    public int getTemperature() {
        return temperature;
    }
    public int getHeatindexm() {
        return heatindexm;
    }
    public int getHum() {
        return hum;
    }
    public String getCondition() {
        return condition;
    }
    public int getFog() {
        return fog;
    }
    public int getHail() {
        return hail;
    }
    public int getThundar() {
        return thundar;
    }
    public int getRain() {
        return rain;
    }
    public int getSnow() {
        return snow;
    }
    public int getTornado() {
        return tornado;
    }
    public int getWdire() {
        return wdire;
    }
    public int getDewptm() {
        return dewptm;
    }
    public int getPrecipm() {
        return precipm;
    }
    public void setPressure(long pressure) {
        this.pressure = pressure;
    }
    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }
    public void setHeatindexm(int heatindexm) {
        this.heatindexm = heatindexm;
    }
    public void setHum(int hum) {
        this.hum = hum;
    }
    public void setCondition(String condition) {
        this.condition = condition;
    }
    public void setFog(int fog) {
        this.fog = fog;
    }
    public void setHail(int hail) {
        this.hail = hail;
    }
    public void setThundar(int thundar) {
        this.thundar = thundar;
    }
    public void setRain(int rain) {
        this.rain = rain;
    }
    public void setSnow(int snow) {
        this.snow = snow;
    }
    public void setTornado(int tornado) {
        this.tornado = tornado;
    }
    public void setWdire(int wdire) {
        this.wdire = wdire;
    }
    public void setDewptm(int dewptm) {
        this.dewptm = dewptm;
    }
    public void setPrecipm(int precipm) {
        this.precipm = precipm;
    }
    public void setVism(int vism) {
        this.vism = vism;
    }
    public void setWdird(int wdird) {
        this.wdird = wdird;
    }
    public void setWspdm(int wspdm) {
        this.wspdm = wspdm;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public climate(long pressure, int temperature, int heatindexm, int hum, String condition, int fog, int hail,
            int thundar, int rain, int snow, int tornado, int wdire, int dewptm, int precipm, int vism, int wdird,
            int wspdm, LocalDateTime createdAt, LocalDate date) {
        this.pressure = pressure;
        this.temperature = temperature;
        this.heatindexm = heatindexm;
        this.hum = hum;
        this.condition = condition;
        this.fog = fog;
        this.hail = hail;
        this.thundar = thundar;
        this.rain = rain;
        this.snow = snow;
        this.tornado = tornado;
        this.wdire = wdire;
        this.dewptm = dewptm;
        this.precipm = precipm;
        this.vism = vism;
        this.wdird = wdird;
        this.wspdm = wspdm;
        this.createdAt = createdAt;
        this.date=date;
    }
    public LocalDate getdate() {
        return date;
    }
    public void setdate(LocalDate date) {
        this.date = date;
    }
    public int getVism() {
        return vism;
    }
    public int getWdird() {
        return wdird;
    }
    public int getWspdm() {
        return wspdm;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
   
    
}
