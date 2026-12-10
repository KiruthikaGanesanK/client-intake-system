package com.freelance.domain;

import java.time.LocalDateTime;

import com.freelance.exception.InvalidEnquiryException;

public class Enquiry {

    private String enquiryId;
    private String description;
    private EnquiryStatus status;
    private LocalDateTime createdDate;

    public Enquiry(String enquiryId, String description){
        this(enquiryId, description, LocalDateTime.now());
    }

    public Enquiry(String enquiryId, String description, LocalDateTime createdDate) {
           if(enquiryId==null ||  enquiryId.isBlank())
            throw new InvalidEnquiryException("Enquiry cannot be null or blank");
        if(description==null || description.isBlank())
             throw new InvalidEnquiryException("Description cannot be null or blank");
        this.enquiryId = enquiryId;
        this.description = description;
        this.status = EnquiryStatus.NEW;
    if (createdDate == null) {
            throw new InvalidEnquiryException("createdDate cannot be null");
        }
        this.createdDate = createdDate;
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
            throw new InvalidEnquiryException("status cant be null");
        }
            this.status=status;
    }
    
}
