/*
 * Decompiled with CFR 0.152.
 */
package com.master.util;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class CoreData {
    public static String getDateFormatAsDb(String user_date) {
        String dd1 = "";
        String mm = "";
        String yyyy = "";
        try {
            dd1 = user_date.substring(0, 2);
            mm = user_date.substring(3, 5);
            yyyy = user_date.substring(6, 10);
        }
        catch (Exception ex) {
            return null;
        }
        return String.valueOf(yyyy) + "-" + mm + "-" + dd1;
    }

    public static String getDateFormatAsUser(String user_date) {
        String dd1 = "";
        String mm = "";
        String yyyy = "";
        try {
            yyyy = user_date.substring(0, 4);
            mm = user_date.substring(5, 7);
            dd1 = user_date.substring(8, 10);
        }
        catch (Exception ex) {
            return null;
        }
        return String.valueOf(dd1) + "/" + mm + "/" + yyyy;
    }

    public static String getMonthFromUserDate(String user_date) {
        String dd1 = "";
        String mm = "";
        String yyyy = "";
        try {
            dd1 = user_date.substring(0, 2);
            mm = user_date.substring(3, 5);
            yyyy = user_date.substring(6, 10);
        }
        catch (Exception ex) {
            return null;
        }
        return mm;
    }

    public static String getYeanFromUserDate(String user_date) {
        String dd1 = "";
        String mm = "";
        String yyyy = "";
        try {
            dd1 = user_date.substring(0, 2);
            mm = user_date.substring(3, 5);
            yyyy = user_date.substring(6, 10);
        }
        catch (Exception ex) {
            return null;
        }
        return yyyy;
    }

    public static String displayDateFrmDbUserFormat(String db_date) {
        String dd = "";
        String mm = "";
        String yy = "";
        try {
            yy = db_date.substring(0, 4);
            mm = db_date.substring(5, 7);
            dd = db_date.substring(8, 10);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return String.valueOf(dd) + "/" + mm + "/" + yy;
    }

    public static String getCurrentTime() {
        String tt = "";
        try {
            String formattedDate;
            Calendar cal = Calendar.getInstance();
            Date date = cal.getTime();
            SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
            tt = formattedDate = dateFormat.format(date);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return tt;
    }

    public static void main(String[] args) {
    }
}

