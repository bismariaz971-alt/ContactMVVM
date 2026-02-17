package com.example.contactmvvm;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

public class AddContact extends AppCompatActivity {
EditText et_Name,et_Number;
Button btnSave,btnCancel;

ContactViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        et_Name = findViewById(R.id.et_name);
        et_Number = findViewById(R.id.et_number);
        btnSave = findViewById(R.id.btn_save);
        btnCancel = findViewById(R.id.btn_cancel);

        viewModel = new ViewModelProvider(this).get(ContactViewModel.class);

       btnSave.setOnClickListener(v -> {
           String name = et_Name.getText().toString().trim();
           String number = et_Number.getText().toString().trim();
           if(name.isEmpty() || number.isEmpty()){
               Toast.makeText(this, "name and number field cant be empty", Toast.LENGTH_SHORT).show();
               return;

           }
           viewModel.addContact(name,number);
           finish();
       });

       btnCancel.setOnClickListener(v -> {
           finish();
       });


    }
}