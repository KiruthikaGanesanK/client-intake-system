package com.freelance;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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
        EnquiryService service = new EnquiryService();

        // combinedconsumer andThen example
        Consumer<Enquiry> displayEnquiryDetails = (enquiry) -> System.out.println(
                "DETAILS: " + enquiry.getEnquiryId() + " | " + enquiry.getDescription() + " | " + enquiry.getStatus());

        Consumer<Enquiry> printAuditLine = (enquiry) -> System.out
                .println("AUDIT: " + enquiry.getEnquiryId() + " | " + enquiry.getStatus());
        Consumer<Enquiry> combinedConsumer = displayEnquiryDetails.andThen(printAuditLine);
        

        // add enquiry with consumer example
        Enquiry e4 = new Enquiry("ENQ104", "Digital marketing");
        e4.setStatus(EnquiryStatus.IN_PROGRESS);
        Consumer<Enquiry> onAdded = (enquiry) -> System.out.println("ADDED: " + enquiry.getEnquiryId());
        service.addEnquiry(e4, onAdded);

        // supplier example
        Supplier<Enquiry> enquirySupplier = () -> new Enquiry("ENQ105", "SEO optimization");
        Enquiry newEnquiry = enquirySupplier.get();
        service.addEnquiry(newEnquiry, onAdded);

        // supplier with sequential id generation example
        AtomicInteger counter = new AtomicInteger(106);
        Supplier<String> sequentialIdSupplier = () -> "ENQ" + counter.getAndIncrement();
        Enquiry sequentialIdEnquiry1 = new Enquiry(sequentialIdSupplier.get(), "Content Writing");
        Enquiry sequentialIdEnquiry2 = new Enquiry(sequentialIdSupplier.get(), "Graphic Design");
        service.addEnquiry(sequentialIdEnquiry1, onAdded);
        service.addEnquiry(sequentialIdEnquiry2, onAdded);

        // integration of supplier, predicate, function and consumer example
        Supplier<Enquiry> enquirySupplier1 = () -> new Enquiry("ENQ108", "SEO optimization");
       Enquiry newEnquiry1 = enquirySupplier1.get();
        service.addEnquiry(newEnquiry1, onAdded);
         List<Enquiry> allNewEnquiries = service.getEnquiriesByStatus(EnquiryStatus.NEW);
        allNewEnquiries.forEach(combinedConsumer);
        
        Predicate<Enquiry> isNewEnquiryPredicate = (enquiry) -> enquiry.getStatus() == EnquiryStatus.NEW;
        Function<Enquiry, String> displayEnquiry = (enquiry) -> "FOLLOW-UP: " + enquiry.getEnquiryId() + " | "
                + enquiry.getDescription() + " | " + enquiry.getStatus();
        Consumer<String> displayNewEnquiry = (message) -> System.out.println(message);
        if (isNewEnquiryPredicate.test(newEnquiry1)) {
            displayNewEnquiry.accept(displayEnquiry.apply(newEnquiry1));
        }

        // stream api example
        Stream<String> getNewEnquiriesStream = service.getAllEnquiries().stream().filter(isNewEnquiryPredicate)
                .map(displayEnquiry);
        getNewEnquiriesStream.forEach(displayNewEnquiry);

        List<String> newEnquiriesList = service.getAllEnquiries().stream().filter(isNewEnquiryPredicate)
                .map(displayEnquiry).toList();
        System.out.println("New Enquiries List size: " + newEnquiriesList.size());

        Map<EnquiryStatus, List<Enquiry>> enquiriesByStatus = service.getAllEnquiries().stream()
                .collect(Collectors.groupingBy(Enquiry::getStatus));
        for (Map.Entry<EnquiryStatus, List<Enquiry>> entry : enquiriesByStatus.entrySet()) {
            System.out.println("Enquiries by Status: " + entry.getKey() + " | Count: " + entry.getValue().size());
        }

    }
}
