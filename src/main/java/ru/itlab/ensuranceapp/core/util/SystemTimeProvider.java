package ru.itlab.ensuranceapp.core.util;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;

/**
 * Системная реализация TimeProvider.
 * Возвращает реальное текущее время.
 */
@Component
@Profile("!test")
public class SystemTimeProvider implements TimeProvider {
    
    private static final ZoneId TIMEZONE = ZoneId.of("Europe/Riga");
    
    @Override
    public Date getCurrentDateTime() {
        return Date.from(getCurrentZonedDateTime().toInstant());
    }
    
    @Override
    public ZonedDateTime getCurrentZonedDateTime() {
        return ZonedDateTime.now(TIMEZONE);
    }
} 