package com.freelance.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import com.freelance.domain.Enquiry;
import com.freelance.domain.EnquiryStatus;
import com.freelance.exception.EnquiryNotFoundException;
import com.freelance.exception.InvalidEnquiryException;

public class EnquiryService {

    private final Map<String, Enquiry> enquiries = new HashMap<>();

    public boolean addEnquiry(Enquiry enquiry) {
        if (enquiry == null) {
            throw new InvalidEnquiryException("enquiry cannot be null");
        }
        if (enquiry.getEnquiryId() == null || enquiry.getEnquiryId().isBlank()) {
            throw new InvalidEnquiryException("enquiry id cannot be null or blank");
        }
        if (enquiries.containsKey(enquiry.getEnquiryId())) {
            return false;
        }

        enquiries.put(enquiry.getEnquiryId(), enquiry);
        return true;
    }

    public Optional<Enquiry> findEnquiryById(String enquiryId) {
        return Optional.ofNullable(enquiries.get(enquiryId));
    }

    public boolean enquiryExists(String enquiryId) {
        return enquiries.containsKey(enquiryId);
    }

    public int getTotalEnquiries() {
        return enquiries.size();
    }

    public List<Enquiry> getAllEnquiries() {

        return new ArrayList<>(enquiries.values());
    }

    public List<Enquiry> getEnquiriesByStatus(EnquiryStatus status) {
        if (status == null) {
            throw new InvalidEnquiryException("Status cannot be null");
        }
        List<Enquiry> filteredEnquiries = new ArrayList<>();
        for (Enquiry enquiry : enquiries.values()) {
            if (enquiry.getStatus() == status) {
                filteredEnquiries.add(enquiry);
            }

        }
        return filteredEnquiries;
    }

    public boolean updateEnquiryStatus(String enquiryId, EnquiryStatus newStatus) {

        if (enquiryId == null || enquiryId.isBlank()) {
            throw new InvalidEnquiryException("enquiryId cannot be null or blank");
        }
        if (newStatus == null) {
            throw new InvalidEnquiryException("newStatus cannot be null");
        }
        Enquiry enquiry = enquiries.get(enquiryId);
        if (enquiry == null) {
            return false;
        }
        enquiry.setStatus(newStatus);
        return true;
    }

    public List<Enquiry> getNewEnquiries() {
        List<Enquiry> newEnquiryList = new ArrayList<>();
        Predicate<Enquiry> isNewEnquiry = (enquiry) -> enquiry.getStatus() == EnquiryStatus.NEW;
        for (Enquiry enquiry : enquiries.values()) {
            if (isNewEnquiry.test(enquiry))
                newEnquiryList.add(enquiry);
        }
        return newEnquiryList;
    }

    public Integer getDescriptionLength(Enquiry e) {
        if (e == null) {
            throw new InvalidEnquiryException("Enquiry cannot be null");
        }
        if (e.getDescription() == null || e.getDescription().isBlank()) {
            throw new InvalidEnquiryException("Description is blank");
        }
        Function<Enquiry, Integer> getLength = (enquiry) -> enquiry.getDescription().length();
        return getLength.apply(e);
    }

    public boolean addEnquiry(Enquiry enquiry, Consumer<Enquiry> onAdded) {
        if (onAdded == null) {
            throw new IllegalArgumentException("onAdded cannot be null");
        }
        if (addEnquiry(enquiry)) {
            onAdded.accept(enquiry);
            return true;
        }
        return false;
    }

    public void forEachEnquiry(Consumer<Enquiry> action) {
        if (action == null) {
            throw new IllegalArgumentException("action cannot be null");
        }
        for (Enquiry enquiry : enquiries.values()) {
            action.accept(enquiry);
        }
    }

    public Enquiry requireEnquiryById(String enquiryId){
        
        if(enquiryId==null || enquiryId.isBlank()){
            throw new InvalidEnquiryException("enquiryId cannot be null or blank");
        }
        Optional<Enquiry> enquiryOptional=findEnquiryById(enquiryId);
        Enquiry enquiry=enquiryOptional.orElseThrow(()->new EnquiryNotFoundException("Enquiry with id "+enquiryId+" not found"));   
        return enquiry;
    }

    public Map<EnquiryStatus, Long> getEnquiryCountsByStatus(){
        Map<EnquiryStatus, Long> countsByStatus=enquiries.values().stream().collect(Collectors.groupingBy(Enquiry::getStatus, Collectors.counting()));
        return countsByStatus;
    }
}
