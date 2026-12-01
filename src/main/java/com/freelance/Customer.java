package com.freelance;

import java.util.ArrayList;
import java.util.List;

public class Customer {
        private String customerId;
        private String name;
        private String email;
        private String phone;
        private List<Enquiry> enquiries= new ArrayList<>();
        public Customer (String customerId, String name, String email,String phone){
                this.customerId=customerId;
                this.name=name;
                this.email=email;
                this.phone=phone;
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
                return enquiries;
        }


}


