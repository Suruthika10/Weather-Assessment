
package com.example.weather.Service;
import com.example.weather.Entity.climate;
import com.example.weather.Repository.climateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
@Service
public class climateService {
@Autowired
    private climateRepository repository;
    public List<climate> getByDate(String date) {
        return repository.findByDate(LocalDate.parse(date));
    }
public List<climate> getByMonth(int month) {
        return repository.findByMonth(month);
    }
    public String getTemperatureStats(int year, int month) {
List<Integer> temps =repository.findTemperatureByYearAndMonth(year, month);
 if (temps.isEmpty()) {
    return "No Data Found";
        }
 Collections.sort(temps);
int min = temps.get(0);
int max = temps.get(temps.size() - 1);
int median;
int size = temps.size();
 if (size % 2 == 0) {
median = (temps.get(size/2 - 1) + temps.get(size/2)) / 2;
        } else {
            median = temps.get(size/2);
}
return "Min: " + min + " | Max: " + max + " | Median: " + median;
    }
}