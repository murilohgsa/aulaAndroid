package com.example.aulaandroid;

import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {
    FrameLayout frameLayout;
    FragmentoA fragmentoA;
    FragmentoB fragmentoB;
    Button buttonA, buttonB;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        buttonA = findViewById(R.id.buttonA);
        buttonB=findViewById(R.id.buttonB);



        FragmentManager fragmentManager = getSupportFragmentManager();

        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.add(R.id.frameLayout,new FragmentoA());
        transaction.commit();

        buttonA.setOnClickListener(v -> {
            FragmentTransaction ft = fragmentManager.beginTransaction();
            ft.replace(R.id.frameLayout,new FragmentoA());
            ft.commit();
        });
        buttonB.setOnClickListener(v -> {
            FragmentTransaction ft = fragmentManager.beginTransaction();

            ft.replace(R.id.frameLayout,new FragmentoB());
            ft.commit();
        });

    }
}