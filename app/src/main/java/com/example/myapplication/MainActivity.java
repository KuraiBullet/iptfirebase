package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    private Button logoutButton;
    private Button mapButton;
    private Button monsterButton;
    private Button resourcesButton;

    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        mAuth = FirebaseAuth.getInstance();


        logoutButton = findViewById(R.id.logoutButton);
        mapButton = findViewById(R.id.mapButton);
        monsterButton = findViewById(R.id.monsterButton);
        resourcesButton = findViewById(R.id.resourcesButton);


        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mAuth.signOut();
                Intent intent = new Intent(MainActivity.this, SignInActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });


        mapButton.setOnClickListener(view ->
                Toast.makeText(MainActivity.this, "You have pressed Map", Toast.LENGTH_SHORT).show()
        );


        monsterButton.setOnClickListener(view ->
                Toast.makeText(MainActivity.this, "You have pressed Monster", Toast.LENGTH_SHORT).show()
        );


        resourcesButton.setOnClickListener(view ->
                Toast.makeText(MainActivity.this, "You have pressed Resources", Toast.LENGTH_SHORT).show()
        );
    }
}
