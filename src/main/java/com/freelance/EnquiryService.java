package com.freelance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;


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

    public List<Enquiry> getNewEnquiries(){
        List<Enquiry> newEnquiryList=new ArrayList<>();
        Predicate<Enquiry> isNewEnquiry=(enquiry)->enquiry.getStatus()==EnquiryStatus.NEW;
        for (Enquiry enquiry : enquiries.values()) {
            if(isNewEnquiry.test(enquiry))
                newEnquiryList.add(enquiry);
        }
         return newEnquiryList;   
        }

        public Integer getDescriptionLength(Enquiry e){
            if(e==null){
                throw new IllegalArgumentException("Enquiry cannot be null");
            }
            if(e.getDescription()==null || e.getDescription().isBlank())
            {
                throw new IllegalArgumentException("Description is blank");
            }
           Function<Enquiry,Integer> getLength=(enquiry)->enquiry.getDescription().length();
           return getLength.apply(e); 
        }

        public boolean addEnquiry(Enquiry enquiry, Consumer<Enquiry> onAdded){
            if(onAdded==null){
                throw new IllegalArgumentException("onAdded cannot be null");
            }
            if(addEnquiry(enquiry)){
                onAdded.accept(enquiry);
                return true;
            }
            return false;
        }
        public void forEachEnquiry(Consumer<Enquiry> action){
            if(action==null){
                throw new IllegalArgumentException("action cannot be null");
            }
            for (Enquiry enquiry : enquiries.values()) {
                action.accept(enquiry);
            }
        }
    }

