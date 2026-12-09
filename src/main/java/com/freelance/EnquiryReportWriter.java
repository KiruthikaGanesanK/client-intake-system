package com.freelance;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class EnquiryReportWriter {
    public void writeReport(List<Enquiry> enquiries,Path outputPath) throws IOException {
        try(BufferedWriter writer = Files.newBufferedWriter(outputPath)){
            for (Enquiry enquiry : enquiries) {
                writer.write(enquiry.getEnquiryId() + " | " + enquiry.getDescription() + " | " + enquiry.getStatus());
                writer.newLine();
            }
        }   
    }
}
