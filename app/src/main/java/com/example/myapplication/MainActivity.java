package com.example.myapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Note noteA = new Note();
        Note noteB = new Note();
        Note noteC = new Note();

        noteA.title = "Do lab3";
        noteA.content = "create class";
        noteA.createdData = "3 out 2006";
        noteA.getSummary();

        noteB.title = "..";
        noteB.content = "..";
        noteB.createdData ="3 out 2006";
        noteB.getSummary();

        User User1 = new User();
        User1.Username = "Breeze";
        User1.Password = "PSru68";
        User1.getLogin();



    }

}