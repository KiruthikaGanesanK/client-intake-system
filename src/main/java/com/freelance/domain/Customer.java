package com.freelance.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Collections;

public class Customer {
        private String customerId;
        private String name;
        private String email;
        private String phone;
        private List<Enquiry> enquiries= new ArrayList<>();
        public Customer (String customerId, String name, String email,String phone){
               
                if(name==null || name.isBlank())
                        throw new IllegalArgumentException("customer name cannot be null or blank");
                
                this.customerId=customerId;
                this.name=name;
                this.email=email;
                this.phone=phone;
        }
        @Override
        public int hashCode() {
                return Objects.hash(customerId);
        }
        public boolean equals(Object obj){

                if(this==obj)
                  return true;
                if (!(obj instanceof Customer)) {
                  return false;
                }
                return Objects.equals( this.customerId,((Customer) obj).customerId);

        }
        

        
        public String getCustomerId(){
                return customerId;
        }
        public String getName(){
                return name;
        }
        public String getEmail(){
                return email;
        }
        public String getPhone(){
                return phone;
        }
        public List<Enquiry> getEnquiries(){
                return Collections.unmodifiableList(enquiries);
        }

        public void addEnquiry(Enquiry enquiry){
                enquiries.add(enquiry);
        }


}


