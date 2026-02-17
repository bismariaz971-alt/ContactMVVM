package com.example.contactmvvm;

import java.util.ArrayList;
import android.util.Log;

 public class ContactRepository {

    private ArrayList<ContactModel> list ;
    private static ContactRepository instance;

    private ContactRepository(){
        list = new ArrayList<>();
    }

    public static ContactRepository getInstance(){
        if(instance == null){
           instance = new  ContactRepository();
        }
        return instance;
    }

    public void addContact(String name,String no){
        list.add(new ContactModel(name,no));
        Log.d("Repository", "Contact added: " + name + ", Total contacts: " + list.size());
    }

    public ArrayList<ContactModel> getAllContacts() {
        return list;
    }
    public void deleteContact(String name){

        ContactModel removeContact = null;
        for(ContactModel contact : list){
            if(contact.getName().equals(name)) {
                removeContact = contact;
                break;
            }
        }
        if(removeContact!=null){
            list.remove(removeContact);
        }
    }
}
