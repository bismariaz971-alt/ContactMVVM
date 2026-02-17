package com.example.contactmvvm;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;

public class ContactViewModel extends ViewModel {
   MutableLiveData<ArrayList<ContactModel>>  contactLiveData;
   ContactRepository repository = ContactRepository.getInstance();



   public  ContactViewModel(){
       contactLiveData = new MutableLiveData<>();
       contactLiveData.setValue(repository.getAllContacts());
   }
   public LiveData<ArrayList<ContactModel>> getContacts(){
       return contactLiveData;

   }
   public void addContact(String name,String number){
       repository.addContact(name,number);
       contactLiveData.setValue(repository.getAllContacts());

       Log.d("ViewModel", "LiveData updated with " + repository.getAllContacts().size() + " contacts");

   }
   public void deleteContact(String name){
      repository.deleteContact(name);
      contactLiveData.setValue(repository.getAllContacts());
   }

    public void refreshContacts() {
        contactLiveData.setValue(repository.getAllContacts());
        Log.d("ViewModel", "Manual refresh, contacts: " + repository.getAllContacts().size());
    }


}
