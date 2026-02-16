package ru.itlab.ensuranceapp.core.util;

import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.concurrent.TimeUnit;

@Component
public class DateTimeUtil {

    private final TimeProvider timeProvider;

    public DateTimeUtil(TimeProvider timeProvider) {
        this.timeProvider = timeProvider;
    }

    public long getDaysBetween(Date date1, Date date2) {
        long diff = date2.getTime() - date1.getTime();
        return TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
    }

    public Date getCurrentDateTime() {
        return timeProvider.getCurrentDateTime();
    }

}
