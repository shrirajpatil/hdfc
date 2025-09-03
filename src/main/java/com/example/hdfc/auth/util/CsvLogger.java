package com.example.hdfc.auth.util;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CsvLogger {

    private static final String FILE_PATH = "auth_log_events.csv";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void logEvent(String level, String message, String variable) {
        String timestamp = LocalDateTime.now().format(formatter);
        String line = String.format("%s,%s,\"%s\",%s%n", timestamp, level, message, variable);

        try (FileWriter writer = new FileWriter(FILE_PATH, true)) {
            writer.write(line);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

//package com.example.hdfc.auth.util;
//
//import java.io.FileWriter;
//import java.io.IOException;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//
//public class CsvLogger {
//
//    private static final String FILE_PATH = "auth_log_events.csv";
//    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//
//    public static void logEvent(String level, String message, String variable) {
//        String timestamp = LocalDateTime.now().format(formatter);
//        String line = String.format("%s,%s,\"%s\",%s%n", timestamp, level, message, variable);
//
//        try (FileWriter writer = new FileWriter(FILE_PATH, true)) {
//            writer.write(line);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//}