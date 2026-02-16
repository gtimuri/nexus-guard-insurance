package ru.itlab.ensuranceapp.core.util;

import java.time.ZonedDateTime;
import java.util.Date;

/**
 * Интерфейс для предоставления текущего времени.
 * Позволяет легко мокировать время в тестах.
 */
public interface TimeProvider {
    
    /**
     * Возвращает текущую дату и время
     * @return текущая дата и время
     */
    Date getCurrentDateTime();
    
    /**
     * Возвращает текущую дату и время как ZonedDateTime
     * @return текущая дата и время как ZonedDateTime
     */
    ZonedDateTime getCurrentZonedDateTime();
} 