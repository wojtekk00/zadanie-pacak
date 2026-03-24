package com.example.myapplication;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button buttonStart;
    EditText editTextCzas;
    TextView textViewPunkty;
    ImageView imageView1, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, imageView9;
    int losowyIndex;
    Random random;
    ArrayList<ImageView> japka;
    int punkty;
    CountDownTimer countDownTimer;
    int czas;
    boolean czyGraWTrakcie = false;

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

        random = new Random();
        buttonStart = findViewById(R.id.buttonStart);
        editTextCzas = findViewById(R.id.editTextCzas);
        textViewPunkty = findViewById(R.id.textViewPunkty);
        imageView1 = findViewById(R.id.imageView1);
        imageView2 = findViewById(R.id.imageView2);
        imageView3 = findViewById(R.id.imageView3);
        imageView4 = findViewById(R.id.imageView4);
        imageView5 = findViewById(R.id.imageView5);
        imageView6 = findViewById(R.id.imageView6);
        imageView7 = findViewById(R.id.imageView7);
        imageView8 = findViewById(R.id.imageView8);
        imageView9 = findViewById(R.id.imageView9);

        japka = new ArrayList<>();
        japka.add(imageView1);
        japka.add(imageView2);
        japka.add(imageView3);
        japka.add(imageView4);
        japka.add(imageView5);
        japka.add(imageView6);
        japka.add(imageView7);
        japka.add(imageView8);
        japka.add(imageView9);

        punkty = 0;

        for (ImageView japko:japka) {
            japko.setClickable(true);
            japko.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (japko.getVisibility() == View.VISIBLE && czyGraWTrakcie){
                        losujNowe();
                        dodajPunkty();
                    }
                }
            });
        }

        buttonStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!editTextCzas.getText().toString().isEmpty()){
                    czas = Integer.parseInt(editTextCzas.getText().toString());
                    if (czas > 0){
                        resetujPunkty();
                        czyGraWTrakcie = true;
                        editTextCzas.setEnabled(false);
                        buttonStart.setEnabled(false);
                        countDownTimer = new CountDownTimer(czas*1000, 1000) {
                            @Override
                            public void onFinish() {
                                editTextCzas.setEnabled(true);
                                buttonStart.setEnabled(true);
                                czyGraWTrakcie = false;
                                ukryjWszystkie();
                            }

                            @Override
                            public void onTick(long l) {
                                editTextCzas.setText(String.valueOf(l/1000));
                            }
                        }.start();
                        losujNowe();
                    }
                }
            }
        });
    }
    public void ukryjWszystkie(){
        for (ImageView japko : japka) {
            japko.setVisibility(View.INVISIBLE);
        }
    }
    public void losujNowe(){
        ukryjWszystkie();
        losowyIndex = random.nextInt(9);
        japka.get(losowyIndex).setVisibility(View.VISIBLE);
    }
    public void dodajPunkty(){
        punkty++;
        textViewPunkty.setText(""+punkty);
    }
    public void resetujPunkty(){
        punkty = 0;
        textViewPunkty.setText(""+punkty);
    }
}