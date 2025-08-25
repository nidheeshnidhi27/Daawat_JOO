package com.codeleven.joomerchant.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class Helper {

    public static String getCurrentTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM HH:mm:ss", Locale.getDefault());
        String formattedDate = sdf.format(new Date());

        System.out.println("Current Date and Time: " + formattedDate);
        return formattedDate;
    }

    public static String getCurrentTimeForSettings() {
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm a", Locale.getDefault());
        String formattedDate = sdf.format(new Date());

        System.out.println("Current Time in : hh:mm a " + formattedDate);
        return formattedDate;
    }

    public static boolean checkEndTime(String endTime) throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("hh:mm a");

        Date end = simpleDateFormat.parse(endTime);
        Date currentTime = simpleDateFormat.parse(getCurrentTimeForSettings());

        if (currentTime.before(end)) {
            // time1 is earlier than time2
            System.out.println("before");
            return true;
        } else if (currentTime.after(end)) {
            // time1 is later than time2
            System.out.println("after");
            return false;


        } else {
            // time1 and time2 are equal
            return false;

        }
    }

    public static String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        String formattedDate = sdf.format(new Date());

        System.out.println("Current Date " + formattedDate);
        return formattedDate;
    }

    public static String changeDateFormat(String date) throws ParseException {
        final String OLD_FORMAT = "yyyy-MM-dd HH:mm:ss";
        final String NEW_FORMAT = "dd-MM-yyyy hh:mm:ss a";

// August 12, 2010
        String oldDateString = date;
        String newDateString;

        SimpleDateFormat sdf = new SimpleDateFormat(OLD_FORMAT);
        Date d = sdf.parse(oldDateString);
        sdf.applyPattern(NEW_FORMAT);
        newDateString = sdf.format(d);
        return newDateString;
    }

    public static String getTimeForAccepted(int deliveryTime) throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM HH:mm:ss", Locale.getDefault());
        String initialTime = getCurrentTime();

        try {
            // Parse the initial time string to a Date object
            Date date = sdf.parse(initialTime);

            // Create a Calendar instance and set it to the parsed date
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);

            // Add 15 minutes
            calendar.add(Calendar.MINUTE, deliveryTime);

            // Get the updated time
            Date updatedDate = calendar.getTime();

            // Format the updated time to a string
            String updatedTime = sdf.format(updatedDate);

            System.out.println("Initial Time: " + initialTime);
            System.out.println("Updated Time: " + updatedTime);

        } catch (ParseException e) {
            e.printStackTrace();
        }

        return null;
    }
}
