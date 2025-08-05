package com.example.registrationapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {
    private TextView username;
    private TextView email;
    private TextView address;
    private TextView phone;
    private TextView gender;
    private TextView marketing;
    private User user;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        username=findViewById(R.id.usernameDisplay);
        email=findViewById(R.id.emailDisplay);
        address=findViewById(R.id.addressDisplay);
        phone=findViewById(R.id.phoneDisplay);
        gender=findViewById(R.id.genderDisplay);
        marketing=findViewById(R.id.marketingDisplay);

        Intent intent=getIntent();
        UserStore store=UserStore.getInstance();
        user=store.getUser(intent.getStringExtra("username"));

        if(user==null) {
            Toast.makeText(getApplicationContext(),"(Dev) User is missing!",Toast.LENGTH_SHORT).show();
            finish();
        }

        username.setText(String.format("Username: %s",user.username));
        email.setText(String.format("Email Address: %s",user.email));
        address.setText(String.format("Address:\n%s",user.address));
        phone.setText(String.format("Phone Number: %s",user.phone));
        gender.setText(String.format("Gender: %s",user.gender.toString().toLowerCase()));
        marketing.setText(String.format("Agreed to marketing: %s",user.sendMarketing?"Yes":"No"));
    }
}