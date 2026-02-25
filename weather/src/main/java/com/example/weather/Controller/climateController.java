package com.example.weather.Controller;
import com.example.weather.Entity.climate;
import com.example.weather.Service.climateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/climate")
public class climateController {
 @Autowired
private climateService service;
    @GetMapping("/date")
    public List<climate> getByDate(@RequestParam String date) {
        return service.getByDate(date);
    }
@GetMapping("/month")
    public List<climate> getByMonth(@RequestParam int month) {
        return service.getByMonth(month);
    }
 @GetMapping("/stats")
    public String getStats(@RequestParam int year,@RequestParam int month) {

        return service.getTemperatureStats(year, month);
    }
}