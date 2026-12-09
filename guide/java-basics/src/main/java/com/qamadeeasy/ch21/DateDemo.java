package com.qamadeeasy.ch21;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateDemo {

    public static void main(String[] args) {
        // #region dates
        LocalDate orderDate = LocalDate.of(2026, 12, 7);
        LocalDate delivery = orderDate.plusDays(5);
        System.out.println("Ordered: " + orderDate);
        System.out.println("Delivery: " + delivery + " (" + delivery.getDayOfWeek() + ")");
        System.out.println("Days between: " + ChronoUnit.DAYS.between(orderDate, delivery));
        System.out.println("Weekend? " + (delivery.getDayOfWeek() == DayOfWeek.SATURDAY
                || delivery.getDayOfWeek() == DayOfWeek.SUNDAY));
        // #endregion

        // #region format
        DateTimeFormatter shopFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.println(orderDate.format(shopFormat));              // 07-12-2026
        LocalDate parsed = LocalDate.parse("25-12-2026", shopFormat);  // text -> date
        System.out.println(parsed.getMonth());
        LocalDateTime t = LocalDateTime.of(2026, 12, 7, 18, 30, 5);
        String stamp = t.format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        System.out.println("screenshot_" + stamp + ".png");
        // #endregion
    }
}
