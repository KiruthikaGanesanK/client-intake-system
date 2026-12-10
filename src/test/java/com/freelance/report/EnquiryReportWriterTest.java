package com.freelance.report;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.freelance.domain.Enquiry;
import com.freelance.domain.EnquiryStatus;


public class EnquiryReportWriterTest {
     @TempDir Path tempDir;
   
     @Test
    public void testWriteReport() throws IOException {
    
      
        Enquiry enquiry1 = new Enquiry("ENQ001", "Website development",
                LocalDateTime.of(2024, 6, 1, 10, 0));    
        Enquiry enquiry2 = new Enquiry("ENQ002", "Mobile application",
               LocalDateTime.of(2024, 6, 2, 11, 0));
        enquiry2.setStatus(EnquiryStatus.IN_PROGRESS);
        EnquiryReportWriter reportWriter = new EnquiryReportWriter();
        Path outputPath = tempDir.resolve("enquiry_report.txt");
        reportWriter.writeReport(List.of(enquiry2,enquiry1), outputPath);

        // Verify that the file was created and contains the expected content
        List<String> lines = Files.readAllLines(outputPath);
        assertEquals(List.of("ENQ001 | Website development | NEW", "ENQ002 | Mobile application | IN_PROGRESS"), lines);
       
    }   

   


}

