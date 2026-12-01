package com.freelance;

import java.time.LocalDateTime;

public class Enquiry {

    private String enquiryId;
    private String description;
    private EnquiryStatus status;
    private LocalDateTime createdDate;

    public Enquiry(String enquiryId, String description){
        this.enquiryId=enquiryId;
        this.description=description;
        this.status=EnquiryStatus.NEW;
        this.createdDate=LocalDateTime.now();
    }
    public String getEnquiryId(){
        return enquiryId;
    }
    public String getDescription(){
        return description;
    }
    public EnquiryStatus getStatus(){
        return status;
    }
    public LocalDateTime getCreatedDate(){
        return createdDate;
    }
    public void setStatus(EnquiryStatus status){
        this.status=status;
    }
}
