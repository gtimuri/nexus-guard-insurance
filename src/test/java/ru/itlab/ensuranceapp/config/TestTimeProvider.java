package ru.itlab.ensuranceapp.config;

import ru.itlab.ensuranceapp.core.util.TimeProvider;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;

/**
 * Тестовая реализация TimeProvider с фиксированным временем.
 * Возвращает фиксированную дату: 2025-01-15 10:00:00 Europe/Riga
 */
@Component
@Profile("test")
public class TestTimeProvider implements TimeProvider {
    
    // Фиксированное время для тестов: 15 января 2025, 10:00:00 по рижскому времени
    private static final ZonedDateTime FIXED_TIME = ZonedDateTime.of(
        2025, 1, 15, 10, 0, 0, 0, 
        ZoneId.of("Europe/Riga")
    );
    
    @Override
    public Date getCurrentDateTime() {
        return Date.from(FIXED_TIME.toInstant());
    }
    
    @Override
    public ZonedDateTime getCurrentZonedDateTime() {
        return FIXED_TIME;
    }
} 