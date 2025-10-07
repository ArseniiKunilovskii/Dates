package com.pluralsight;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.TimeZone;

public class FormatDates {
    public static void main(String[] args) {
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter formatter3 = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        DateTimeFormatter formatter4 = DateTimeFormatter.ofPattern("E, MMM d, yyyy HH:mm");
        DateTimeFormatter formatter5 = DateTimeFormatter.ofPattern("hh:mm 'on' yyyy-MM-dd ' in local time zone'");

        LocalDateTime date = LocalDateTime.now();

        System.out.println(date.format(formatter1));
        System.out.println(date.format(formatter2));
        System.out.println(date.format(formatter3));
        System.out.println(date.format(formatter4));
        System.out.println(date.format(formatter5));

        DateFormat df = new SimpleDateFormat("E, MMM d, yyyy HH:mm ' It is GMT time'");
        df.setTimeZone(TimeZone.getTimeZone("GMT"));
        Date dateGMT = new Date();

        System.out.println(df.format(dateGMT));


    }
}
