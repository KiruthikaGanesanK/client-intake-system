package com.freelance;

import java.time.LocalDateTime;

public class Enquiry {

    private String enquiryId;
    private String description;
    private EnquiryStatus status;
    private LocalDateTime createdDate;

    public Enquiry(String enquiryId, String description){
        if(enquiryId==null ||  enquiryId.isBlank())
            throw new IllegalArgumentException("Enquiry cannot be null or blank");
        if(description==null || description.isBlank())
             throw new IllegalArgumentException("Description cannot be null or blank");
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
        
        if(status==null){
            throw new IllegalArgumentException("status cant be null");
        }
            this.status=status;
    }
    
}
