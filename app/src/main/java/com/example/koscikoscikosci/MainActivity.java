package com.example.koscikoscikosci;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private Button buttonRzuc;

    private Button buttonReset;

    private TextView wynik;
    private TextView sumaWynikow;
    private ImageView[] imagesView;
    private ListView lista;
    private ArrayList<String> kosciLista;
    private ArrayAdapter<String> arrayAdapter;

    private int wartoscKosci[];

    private int wynikWszystkichRzutow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        buttonRzuc = findViewById(R.id.button);
        buttonReset = findViewById(R.id.button2);
        wynik = findViewById(R.id.textViewWynik);
        sumaWynikow = findViewById(R.id.textViewWynikSuma);
        imagesView = new ImageView[]{
                findViewById(R.id.imageView),
                findViewById(R.id.imageView2),
                findViewById(R.id.imageView3),
                findViewById(R.id.imageView4),
                findViewById(R.id.imageView5),
        };
        int[] obrazyDoWyswietlania = new int[]{
                R.drawable.question,
                R.drawable.k1,
                R.drawable.k2,
                R.drawable.k3,
                R.drawable.k4,
                R.drawable.k5,
                R.drawable.k6,
        };
        lista = findViewById(R.id.lista);
        kosciLista = new ArrayList<>();

        kosciLista.add("Para");
        kosciLista.add("2 Pary");
        kosciLista.add("Trójka");
        kosciLista.add("Kareta");
        kosciLista.add("Poker");
        kosciLista.add("Full");
        kosciLista.add("Mały street");
        kosciLista.add("Duzy street");

        arrayAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, kosciLista);
        lista.setAdapter(arrayAdapter);

        buttonRzuc.setOnClickListener(

                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        losujKosci();
                        for (int i = 0; i < wartoscKosci.length; i++) {
                            imagesView[i].setImageResource(obrazyDoWyswietlania[wartoscKosci[i]]);
                        }
                        int wynikRzutuKoscmi = wynikRzutu();
                        wynik.setText("Wynik rzutu " + wynikRzutuKoscmi);
                        wynikWszystkichRzutow += wynikRzutuKoscmi;
                        sumaWynikow.setText("Wynik wszystkich rzutów " + wynikWszystkichRzutow);

                        kosciLista.set(0, "Para: "+policzPary());
                        kosciLista.set(1, "2 Pary: "+policzDwiePary());
                        kosciLista.set(2, "Trójka: "+policzTrojke());
                        kosciLista.set(3, "Kareta: "+policzKarete());
                        kosciLista.set(4, "Poker: "+policzPoker());
                        kosciLista.set(5, "Full: "+policzFull());
                        kosciLista.set(6, "Mały street: "+policzMalyStreet());
                        kosciLista.set(7, "Duży street: "+policzDuzyStreet());
                        arrayAdapter.notifyDataSetChanged();
                    }
                }
        );
        buttonReset.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for (int i = 0; i < imagesView.length; i++) {
                            imagesView[i].setImageResource(obrazyDoWyswietlania[0]);
                        }
                        wynikWszystkichRzutow = 0;
                        wynik.setText("Wynik rzutu 0");
                        sumaWynikow.setText("Wynik wszystkich rzutow 0");

                        kosciLista.set(0, "Para: ");
                        kosciLista.set(1, "2 Pary: ");
                        kosciLista.set(2, "Trójka: ");
                        kosciLista.set(3, "Kareta: ");
                        kosciLista.set(4, "Poker: ");
                        kosciLista.set(5, "Full: ");
                        kosciLista.set(6, "Mały street: ");
                        kosciLista.set(7, "Duży street: ");
                        arrayAdapter.notifyDataSetChanged();
                    }
                }
        );
    }

    private int wynikRzutu() {
        int wynikRzutu = 0;
        //obliczanie sumy wszystkich kosci -> w zadania było powtarzających
        for (int i = 0; i < wartoscKosci.length; i++) {
            wynikRzutu += wartoscKosci[i];
        }

        return wynikRzutu;
    }

    private void losujKosci() {
        wartoscKosci = new int[5];
        Random random = new Random();
        for (int i = 0; i < wartoscKosci.length; i++) {
            wartoscKosci[i] = random.nextInt(6) + 1;
        }
        wartoscKosci = new int[]{1,1,1,1,1};
    }

    private int policzPary() {
        int[] count = new int[7];
        for (int v : wartoscKosci) count[v]++;

        int maxPara = 0;
        for (int i = 1; i <= 6; i++) {
            if (count[i] >= 2) {
                maxPara = i;
            }
        }
        return maxPara * 2;
    }

    private int policzDwiePary() {
        int[] count = new int[7];
        for (int v : wartoscKosci) count[v]++;

        int znalezione = 0;
        int suma = 0;

        for (int i = 6; i >= 1; i--) {
            if (count[i] >= 2) {
                znalezione++;
                suma += i * 2;
            }
            if (znalezione == 2) return suma;
        }
        return 0;
    }
    private int policzTrojke() {
        int[] count = new int[7];
        for (int v : wartoscKosci) count[v]++;

        for (int i = 6; i >= 1; i--) {
            if (count[i] >= 3) return i * 3;
        }
        return 0;
    }
    private int policzKarete() {
        int[] count = new int[7];
        for (int v : wartoscKosci) count[v]++;

        for (int i = 6; i >= 1; i--) {
            if (count[i] == 4) return i * 4;
        }
        return 0;
    }

    private int policzPoker() {
        int[] count = new int[7];
        for (int v : wartoscKosci) count[v]++;

        for (int i = 6; i >= 1; i--) {
            if (count[i] == 5) return i * 5;
        }
        return 0;
    }

    private int policzFull() {
        int[] count = new int[7];
        boolean trojka = false;
        boolean para = false;
        int suma = 0;

        for (int i = 1; i <= 6; i++) {
            if (count[i] >= 3) {
                trojka = true;
                suma += i * 3;
            }
            if (count[i] >= 2) {
                para = true;
                suma += i * 2;
            }
        }

        if (trojka && para) return suma;
        return 0;
    }
    private int policzMalyStreet() {
        boolean[] has = new boolean[7];
        for (int v : wartoscKosci) has[v] = true;

        if (has[1] && has[2] && has[3] && has[4] && has[5]) {
            int suma = 1 + 2 + 3 + 4 + 5;
            return suma;
        }
        return 0;
    }

    private int policzDuzyStreet() {
        boolean[] has = new boolean[7];
        for (int v : wartoscKosci) has[v] = true;

        if (has[2] && has[3] && has[4] && has[5] && has[6]) {
            int suma = 2 + 3 + 4 + 5 + 6;
            return suma;
        }
        return 0;
    }



}