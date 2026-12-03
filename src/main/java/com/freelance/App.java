package com.freelance;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Set<String> emails = new LinkedHashSet<String>();
        emails.add("arun@gmail.com");
        emails.add("priya@gmail.com");
        emails.add("kumar@gmail.com");
        emails.add("arun@gmail.com");
        System.out.println(emails.size());
        for (String string : emails) {
            System.out.println(string);
        }

        Enquiry e1 = new Enquiry("ENQ101", "Website development");
        Enquiry e2 = new Enquiry("ENQ102", "Mobile application");
        Enquiry e3 = new Enquiry("ENQ103", "Database management");

        e2.setStatus(EnquiryStatus.IN_PROGRESS);
        e3.setStatus(EnquiryStatus.COMPLETED);
        EnquiryService es2 = new EnquiryService();
        es2.addEnquiry(e1);
        es2.addEnquiry(e2);
        es2.addEnquiry(e3);

        System.out.println("NEW enquiries:");

        for (Enquiry e : es2.getEnquiriesByStatus(EnquiryStatus.NEW)) {
            System.out.println(e.getEnquiryId() + " - " + e.getDescription());
        }
        System.out.println(es2.updateEnquiryStatus(
                "ENQ101", EnquiryStatus.COMPLETED));

        System.out.println(es2.updateEnquiryStatus(
                "ENQ999", EnquiryStatus.COMPLETED));

        System.out.println(es2.findEnquiryById("ENQ101").getStatus());

    }

}
