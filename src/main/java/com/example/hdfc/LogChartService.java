//package com.example.hdfc;
//
//import org.jfree.chart.ChartFactory;
//import org.jfree.chart.ChartUtils;
//import org.jfree.chart.JFreeChart;
//import org.jfree.data.category.DefaultCategoryDataset;
//import org.springframework.stereotype.Service;
//
//import java.io.ByteArrayOutputStream;
//import java.nio.file.Files;
//import java.nio.file.Paths;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//import java.util.*;
//
//import org.jfree.chart.plot.CategoryPlot;
//import org.jfree.chart.axis.NumberAxis;
//import org.jfree.chart.axis.NumberTickUnit;
//
//@Service
//public class LogChartService {
//    public byte[] generateLoginAttemptsChart() throws Exception {
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//        List<String> lines = Files.readAllLines(Paths.get("/Users/SHRIRAJP/Downloads/hdfc/auth_log_events.csv"));
//
//        LocalDateTime latest = null;
//        for (String line : lines) {
//            String[] parts = line.split(",");
//            if (parts.length >= 1) {
//                try {
//                    LocalDateTime dt = LocalDateTime.parse(parts[0].trim().substring(0, 19), formatter);
//                    if (latest == null || dt.isAfter(latest)) {
//                        latest = dt;
//                    }
//                } catch (Exception e) {
//                    System.err.println("Error parsing timestamp: " + line + " - " + e.getMessage());
//                }
//            }
//        }
//
//        if (latest == null) throw new RuntimeException("No valid timestamps found in CSV.");
//
//        Map<String, Integer> minuteCounts = new LinkedHashMap<>();
//        for (String line : lines) {
//            String[] parts = line.split(",");
//            if (parts.length >= 4) {
//                try {
//                    LocalDateTime dt = LocalDateTime.parse(parts[0].trim().substring(0, 19), formatter);
//                    if (!dt.isBefore(latest.minusMinutes(5))) {
//                        if (parts[2].trim().replace("\"", "").equals("Login attempt for user")) {
//                            String minute = parts[0].trim().substring(0, 16);
//                            minuteCounts.put(minute, minuteCounts.getOrDefault(minute, 0) + 1);
//                        }
//                    }
//                } catch (Exception e) {
//                    System.err.println("Error processing line: " + line + " - " + e.getMessage());
//                }
//            }
//        }
//
//        if (minuteCounts.isEmpty()) throw new RuntimeException("No login attempts found in last 5 minutes.");
//
//        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
//        for (Map.Entry<String, Integer> entry : minuteCounts.entrySet()) {
//            dataset.addValue(entry.getValue(), "LoginAttempts", entry.getKey());
//        }
//
//        JFreeChart lineChart = ChartFactory.createLineChart(
//                "Login Attempts Last 5 Minutes", "Time", "Count", dataset);
//
//        ByteArrayOutputStream baos = new ByteArrayOutputStream();
//        ChartUtils.writeChartAsPNG(baos, lineChart, 1200, 1200);
//        return baos.toByteArray();
//    }
//}


//package com.example.hdfc;
//
//import org.jfree.chart.ChartFactory;
//import org.jfree.chart.ChartUtils;
//import org.jfree.chart.JFreeChart;
//import org.jfree.data.category.DefaultCategoryDataset;
//import org.springframework.stereotype.Service;
//
//import java.io.ByteArrayOutputStream;
//import java.nio.file.Files;
//import java.nio.file.Paths;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//import java.util.*;
//
//@Service
//public class LogChartService {
//    public byte[] generateLoginAttemptsChart() throws Exception {
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//        List<String> lines = Files.readAllLines(Paths.get("/Users/SHRIRAJP/Downloads/hdfc/auth_log_events.csv"));
//
//        LocalDateTime latest = null;
//        for (String line : lines) {
//            String[] parts = line.split(",");
//            if (parts.length >= 1) {
//                try {
//                    LocalDateTime dt = LocalDateTime.parse(parts[0].trim().substring(0, 19), formatter);
//                    if (latest == null || dt.isAfter(latest)) {
//                        latest = dt;
//                    }
//                } catch (Exception e) {
//                    System.err.println("Error parsing timestamp: " + line + " - " + e.getMessage());
//                }
//            }
//        }
//
//        if (latest == null) throw new RuntimeException("No valid timestamps found in CSV.");
//
//        Map<String, Integer> minuteCounts = new LinkedHashMap<>();
//        for (String line : lines) {
//            String[] parts = line.split(",");
//            if (parts.length >= 4) {
//                try {
//                    LocalDateTime dt = LocalDateTime.parse(parts[0].trim().substring(0, 19), formatter);
//                    if (!dt.isBefore(latest.minusMinutes(5))) {
//                        if (parts[2].trim().replace("\"", "").equals("Login attempt for user")) {
//                            String minute = parts[0].trim().substring(0, 16);
//                            minuteCounts.put(minute, minuteCounts.getOrDefault(minute, 0) + 1);
//                        }
//                    }
//                } catch (Exception e) {
//                    System.err.println("Error processing line: " + line + " - " + e.getMessage());
//                }
//            }
//        }
//
//        if (minuteCounts.isEmpty()) throw new RuntimeException("No login attempts found in last 5 minutes.");
//
//        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
//        for (Map.Entry<String, Integer> entry : minuteCounts.entrySet()) {
//            dataset.addValue(entry.getValue(), "LoginAttempts", entry.getKey());
//        }
//
//        JFreeChart lineChart = ChartFactory.createLineChart(
//                "Login Attempts Last 5 Minutes", "Time", "Count", dataset);
//
//        ByteArrayOutputStream baos = new ByteArrayOutputStream();
//        ChartUtils.writeChartAsPNG(baos, lineChart, 1200, 600);
//        return baos.toByteArray();
//    }
//}
//
//


package com.example.hdfc;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.axis.NumberTickUnit;

@Service
public class LogChartService {
    public byte[] generateLoginAttemptsChart() throws Exception {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        List<String> lines = Files.readAllLines(Paths.get("/Users/SHRIRAJP/Downloads/hdfc/auth_log_events.csv"));

        LocalDateTime latest = null;
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 1) {
                try {
                    LocalDateTime dt = LocalDateTime.parse(parts[0].trim().substring(0, 19), formatter);
                    if (latest == null || dt.isAfter(latest)) {
                        latest = dt;
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing timestamp: " + line + " - " + e.getMessage());
                }
            }
        }

        if (latest == null) throw new RuntimeException("No valid timestamps found in CSV.");

        Map<String, Integer> minuteCounts = new LinkedHashMap<>();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 4) {
                try {
                    LocalDateTime dt = LocalDateTime.parse(parts[0].trim().substring(0, 19), formatter);
                    if (!dt.isBefore(latest.minusMinutes(5))) {
                        if (parts[2].trim().replace("\"", "").equals("Login attempt for user")) {
                            String minute = parts[0].trim().substring(0, 16);
                            minuteCounts.put(minute, minuteCounts.getOrDefault(minute, 0) + 1);
                        }
                    }
                } catch (Exception e) {
                    System.err.println("Error processing line: " + line + " - " + e.getMessage());
                }
            }
        }

        if (minuteCounts.isEmpty()) throw new RuntimeException("No login attempts found in last 5 minutes.");

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (Map.Entry<String, Integer> entry : minuteCounts.entrySet()) {
            dataset.addValue(entry.getValue(), "LoginAttempts", entry.getKey());
        }

        JFreeChart lineChart = ChartFactory.createLineChart(
                "Login Attempts Last 5 Minutes", "Time", "Count", dataset);

        // Force Y-axis to show only whole numbers
        CategoryPlot plot = lineChart.getCategoryPlot();
        NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
        rangeAxis.setTickUnit(new NumberTickUnit(1));
        rangeAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ChartUtils.writeChartAsPNG(baos, lineChart, 1200, 1200);
        return baos.toByteArray();
    }
}
