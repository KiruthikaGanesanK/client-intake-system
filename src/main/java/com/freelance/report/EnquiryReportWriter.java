package com.freelance.report;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

import com.freelance.domain.Enquiry;

public class EnquiryReportWriter {
    public void writeReport(List<Enquiry> enquiries,Path outputPath) throws IOException {
        List<Enquiry> sortedEnquiries = enquiries.stream()
                .sorted(Comparator.comparing(Enquiry::getCreatedDate))
                .toList();
        try(BufferedWriter writer = Files.newBufferedWriter(outputPath)){
            for (Enquiry enquiry : sortedEnquiries) {
                writer.write(enquiry.getEnquiryId() + " | " + enquiry.getDescription() + " | " + enquiry.getStatus());
                writer.newLine();
            }
        }   
    }
}
