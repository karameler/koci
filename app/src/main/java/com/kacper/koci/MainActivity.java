package com.kacper.koci;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {


    public int m = 0;
    public int l = 0, suma=0,wynik=0;

    Random random = new Random();


    private String[] zdjecia = {"k1", "k2", "k3", "k4", "k5", "k6", "question"};
    private String[] pola = {"kosc1", "kosc2", "kosc3", "kosc4", "kosc5", "kosc6"};
    private ImageView[] diceViews = new ImageView[5];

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
        Button rzut = findViewById(R.id.rzut);
        Button resseti = findViewById(R.id.resseti);
        TextView wyniklos = findViewById(R.id.wyniklos);
        TextView wynikgry = findViewById(R.id.wynikgry);
        diceViews[0] = findViewById(R.id.kosc1);
        diceViews[1] = findViewById(R.id.kosc2);
        diceViews[2] = findViewById(R.id.kosc3);
        diceViews[3] = findViewById(R.id.kosc4);
        diceViews[4] = findViewById(R.id.kosc5);

        rzut.setOnClickListener(v -> {
            suma = 0;

            List<Integer> lister = new ArrayList<>();
            List<Integer> jes = new ArrayList<>();
            for(int i = 0; i<5;i++){
                int r = random.nextInt(6) + 1;
                int id = getResources().getIdentifier("k" + r, "drawable", getPackageName());
                diceViews[i].setImageResource(id);
                if (lister.contains(r)) {
                    if (jes.contains(r)) {
                        suma = suma + r;
                    } else {
                        suma = suma + (r * 2);
                        jes.add(r);
                    }
                } else {
                }
                lister.add(r);
            }
            wynik += suma;
            wyniklos.setText("Wynik tego losowania: " + suma);
            wynikgry.setText("Wynik gry: " + wynik);
        });
        resseti.setOnClickListener(v ->{
                for (ImageView img : diceViews)
                    img.setImageResource(R.drawable.question);

                wynik = 0;

                wyniklos.setText("Wynik tego losowania: 0");
                wynikgry.setText("Wynik gry: 0");
        });
    }
}