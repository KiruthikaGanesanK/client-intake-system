package com.freelance;

public record Customer(int id, String name, String email) {
public Customer{
    if(id<=0)
        throw new IllegalArgumentException("invalid id");
   if(name.isBlank())
        throw new IllegalArgumentException("invalid name");
if(email.isBlank())
        throw new IllegalArgumentException("invalid email");

}
}

