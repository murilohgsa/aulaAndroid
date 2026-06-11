package com.example.aulaandroid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

    import java.util.Arrays;

    public class MainActivity extends AppCompatActivity {
        ListView lv;
        String nomes[] = new String[]{"João", "Hudson", "Murilo", "Romulo", "Isabela", "Gabriel", "Andrei"};

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);
            lv=findViewById(R.id.listView);

            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    getApplicationContext(),
                    android.R.layout.simple_list_item_1,
                    android.R.id.text1,
                    nomes
            );
            lv.setOnItemClickListener((parent, view, position, id) -> {
                Toast.makeText(this, nomes[position], Toast.LENGTH_LONG).show();
                Intent i = new Intent(getApplicationContext(), ExibeDados.class);
                i.putExtra("user", nomes[position]);
                startActivity(i);
            });
            lv.setAdapter(adapter);

        }
    }