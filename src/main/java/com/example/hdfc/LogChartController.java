//package com.example.hdfc;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/chart")
//public class LogChartController {
//
//    @Autowired
//    private LogChartService logChartService;
//
//    @GetMapping("/login-attempts")
//    public ResponseEntity<byte[]> generateChart() throws Exception {
//        byte[] chartBytes = logChartService.generateLoginAttemptsChart();
//        return ResponseEntity.ok()
//                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=chart.png")
//                .contentType(MediaType.IMAGE_PNG)
//                .body(chartBytes);
//    }
//}

package com.example.hdfc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chart")
public class LogChartController {

    @Autowired
    private LogChartService logChartService;

    @GetMapping("/login-attempts")
    public ResponseEntity<byte[]> generateChart() throws Exception {
        byte[] chartBytes = logChartService.generateLoginAttemptsChart();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=chart.png")
                .contentType(MediaType.IMAGE_PNG)
                .body(chartBytes);
    }
}