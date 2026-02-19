package com.example.kosciegz;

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

    Random random;
    List<Integer> lista_rzutow;
    Button button_rzuc, button_reset;
    TextView wynik_losowania, wynik_gry;
    int wynik_gry_int;
    ImageView image1, image2, image3, image4, image5;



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

        button_rzuc = findViewById(R.id.button_rzuc);
        button_reset = findViewById(R.id.button_reset);

        image1 = findViewById(R.id.image1);
        image2 = findViewById(R.id.image2);
        image3 = findViewById(R.id.image3);
        image4 = findViewById(R.id.image4);
        image5 = findViewById(R.id.image5);

        wynik_gry = findViewById(R.id.wynik_gry);
        wynik_losowania = findViewById(R.id.wynik_losowania);

        ImageView[] diceImages = {image1, image2, image3, image4, image5};

        random = new Random();
        lista_rzutow = new ArrayList<>();

        button_rzuc.setOnClickListener(v-> {
            lista_rzutow.clear();
            for (int i = 0; i < 5; i++) {
                lista_rzutow.add(random.nextInt(6)+1);
            }

            for (int i = 0; i < diceImages.length; i++) {
                int diceValue = lista_rzutow.get(i);
                diceImages[i].setImageResource(getDiceDrawable(diceValue));
            }

            wynik_losowania.setText("Wynik tego losowania: " + obliczSuma(lista_rzutow));
            wynik_gry_int += obliczSuma(lista_rzutow);
            wynik_gry.setText("Wynik gry: " + wynik_gry_int);


        });

        button_reset.setOnClickListener(v-> {
            lista_rzutow.clear();

            for (ImageView diceImage : diceImages) {
                diceImage.setImageResource(R.drawable.question);
            }

            wynik_losowania.setText("Wynik tego losowania: 0");
            wynik_gry_int = 0;
            wynik_gry.setText("Wynik gry: " + wynik_gry_int);
        });


    }

    public int obliczSuma(List<Integer> lista){
        int suma = 0;
        for (int liczba : lista) {
            suma += liczba;
        }
        return suma;
    }

    private int getDiceDrawable(int value) {
        switch (value) {
            case 1:
                return R.drawable.k1;
            case 2:
                return R.drawable.k2;
            case 3:
                return R.drawable.k3;
            case 4:
                return R.drawable.k4;
            case 5:
                return R.drawable.k5;
            case 6:
                return R.drawable.k6;
            default:
                return R.drawable.question;
        }
    }
}
