package com.example.myapplication;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    Button buttonDalej;
    TextView textViewTresc;
    RadioButton radioOdpA;
    RadioButton radioOdpB;
    RadioButton radioOdpC;
    ImageView imageViewZdjecie;
    int liczbaPunktow = 0;
    int obecnyIndex = 0;
    ArrayList<PytanieZamkniete> pytaniaZamkniete;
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
        buttonDalej = findViewById(R.id.buttonDalej);
        textViewTresc = findViewById(R.id.textViewTrescPytania);
        radioOdpA = findViewById(R.id.radioButtonOdpA);
        radioOdpB = findViewById(R.id.radioButtonOdpB);
        radioOdpC = findViewById(R.id.radioButtonOdpC);
        imageViewZdjecie = findViewById(R.id.imageViewZdjecieDoPytania);

        pytaniaZamkniete = new ArrayList<>();
        pytaniaZamkniete.add(new PytanieZamkniete("Które to schronisko?", R.drawable.zad1, "Na Rysiance.", "Na Wielkiej Raczy.", "Na Wielkiej Rycerzowej.", 'B'));
        pytaniaZamkniete.add(new PytanieZamkniete("Zwierzę na zdjęciu to", R.drawable.zad2, "owczarek.", "wilk.", "kozica.", 'A'));
        pytaniaZamkniete.add(new PytanieZamkniete("W oddali są widoczne", R.drawable.zad3, "Himalaje.", "Alpy.", "Tatry", 'C'));

        buttonDalej.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        char odpowiedzZaznaczona = '0';
                        if (radioOdpA.isChecked())
                            odpowiedzZaznaczona = 'A';
                        else if (radioOdpB.isChecked())
                            odpowiedzZaznaczona = 'B';
                        else if (radioOdpC.isChecked())
                            odpowiedzZaznaczona = 'C';

                        if (pytaniaZamkniete.get(obecnyIndex).sprawdzOdpowiedz(odpowiedzZaznaczona))
                            liczbaPunktow++;

                        radioOdpA.setChecked(false);
                        radioOdpB.setChecked(false);
                        radioOdpC.setChecked(false);

                        obecnyIndex++;

                        if(obecnyIndex >= pytaniaZamkniete.size()){
                            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                            builder.setTitle("Ilosc punktów: " + liczbaPunktow);
                            builder.setMessage("Czy chcesz zaczać jeszce raz?");
                            builder.setPositiveButton("Tak", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialogInterface, int i) {
                                    liczbaPunktow = 0;
                                }
                            });
                            builder.setNegativeButton("Nie", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialogInterface, int i) {
                                    System.exit(0);
                                }
                            });

                            AlertDialog dialog = builder.create();
                            dialog.show();
                            obecnyIndex = 0;
                        }


                        imageViewZdjecie.setImageResource(pytaniaZamkniete.get(obecnyIndex).getIdZdjPytania());

                        textViewTresc.setText(pytaniaZamkniete.get(obecnyIndex).getTrescPytania());

                        radioOdpA.setText(pytaniaZamkniete.get(obecnyIndex).getTrescOdpwiedzA());
                        radioOdpB.setText(pytaniaZamkniete.get(obecnyIndex).getTrescOdpwiedzB());
                        radioOdpC.setText(pytaniaZamkniete.get(obecnyIndex).getTrescOdpwiedzC());
                    }
                }
        );
    }
}