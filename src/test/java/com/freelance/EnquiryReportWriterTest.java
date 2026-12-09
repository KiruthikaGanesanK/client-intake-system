package com.freelance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class EnquiryReportWriterTest {
     @TempDir Path tempDir;
   
     @Test
    public void testWriteReport() throws IOException {
    
      
        Enquiry enquiry1 = new Enquiry("ENQ001", "Website development");    
        Enquiry enquiry2 = new Enquiry("ENQ002", "Mobile application"); 
        enquiry2.setStatus(EnquiryStatus.IN_PROGRESS);
        EnquiryReportWriter reportWriter = new EnquiryReportWriter();
        Path outputPath = tempDir.resolve("enquiry_report.txt");
        reportWriter.writeReport(List.of(enquiry1, enquiry2), outputPath);

        // Verify that the file was created and contains the expected content
        List<String> lines = Files.readAllLines(outputPath);
        assertEquals(List.of("ENQ001 | Website development | NEW", "ENQ002 | Mobile application | IN_PROGRESS"), lines);
       
    }   

   


}

