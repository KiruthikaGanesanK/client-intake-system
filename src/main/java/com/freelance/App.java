package com.freelance;

import com.freelance.Employee;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Customer customer1=new Customer("001","Arun","abc@gmail.com","9887766552");
        Enquiry enq1=new Enquiry("ENQ101", "Website development");
        Enquiry enq2=new Enquiry("ENQ102", "mobile Application");

       customer1.getEnquiries().add(enq1);
       customer1.getEnquiries().add(enq2);
       customer1.getEnquiries().get(1).setStatus(EnquiryStatus.IN_PROGRESS);

System.out.println(customer1.getCustomerId() + " " +customer1.getName() + " " +customer1.getEnquiries().size() +customer1.getEnquiries().get(0).getStatus()+ " " + customer1.getEnquiries().get(1).getStatus());
    }
}
