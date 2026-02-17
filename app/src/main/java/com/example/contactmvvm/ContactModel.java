package com.example.contactmvvm;

public class ContactModel {
     private String name;
    private String phoneNumber;

    public ContactModel(String name,String phoneNumber){
        this.name = name;
        this.phoneNumber = phoneNumber;
    }
    public void setName(String name){
        this.name = name;

    }
    public void setPhoneNumber(String   no){
        this.phoneNumber = no;

    }
    public String getName(){
        return name;

    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
}
