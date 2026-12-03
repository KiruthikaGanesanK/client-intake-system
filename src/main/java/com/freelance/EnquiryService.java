package com.freelance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class EnquiryService {

    private final  Map<String, Enquiry> enquiries = new HashMap<>();
    
    public boolean addEnquiry(Enquiry enquiry){
        if (enquiry == null){
            throw new IllegalArgumentException("enquiry cannot be null");
        }
        if(enquiry.getEnquiryId()==null || enquiry.getEnquiryId().isBlank()){
            throw new IllegalArgumentException("enquiry id cannot be null or blank");
           
        }
        if (enquiries.containsKey(enquiry.getEnquiryId())) {
        return false;
    }

    enquiries.put(enquiry.getEnquiryId(), enquiry);
    return true;
    }
    public Enquiry findEnquiryById(String enquiryId){
        return enquiries.get(enquiryId);
    }
    public boolean enquiryExists(String enquiryId){
        return enquiries.containsKey(enquiryId);
    }
    public int getTotalEnquiries(){
        return enquiries.size();
    }
    public List<Enquiry> getAllEnquiries(){
        
       return new ArrayList<>(enquiries.values());
    }    
    public List<Enquiry> getEnquiriesByStatus(EnquiryStatus status){
        if(status==null)
        {
            throw new IllegalArgumentException("Status cannot be null");
        }
        List<Enquiry> filteredEnquiries=new ArrayList<>();
        for (Enquiry enquiry : enquiries.values()) {
            if(enquiry.getStatus()==status){
         filteredEnquiries.add(enquiry);   
            }
            
        }
        return filteredEnquiries;
    }
    public boolean updateEnquiryStatus(String enquiryId, EnquiryStatus newStatus){
       Enquiry enquiry = enquiries.get(enquiryId);

        if (enquiry == null) {
            return false;
            }
enquiry.setStatus(newStatus);
return true;
    }
}
