package com.example.weather.Repository;
import com.example.weather.Entity.climate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;
public interface climateRepository extends JpaRepository<climate, Long> {
    List<climate> findByDate(LocalDate date);
    @Query("SELECT c FROM Climate c WHERE MONTH(c.date) = :month")
    List<climate> findByMonth(@Param("month") int month);
    @Query("SELECT c.temperature FROM Climate c WHERE YEAR(c.date) = :year AND MONTH(c.date) = :month")
    List<Integer> findTemperatureByYearAndMonth(@Param("year") int year,@Param("month") int month);
}