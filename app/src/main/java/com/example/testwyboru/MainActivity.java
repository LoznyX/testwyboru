package com.example.testwyboru;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {


        private ArrayList<Pytanie> pytanieArrayList;
        private RadioGroup radioGroup;
        private TextView tresc;
        private RadioButton radioButtonA, radioButtonB, radioButtonC, radioButtonD;

        private RadioButton[] radioButtons;

        private  TextView popOdptxt;
        private Button nastepne;
        private int aktualnePytanie = 0;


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

            popOdptxt = findViewById(R.id.textpopodp);
            tresc = findViewById(R.id.text11);
            radioGroup = findViewById(R.id.radioGrup);
            radioButtonA = findViewById(R.id.radioButtonA);
            radioButtonB = findViewById(R.id.radioButtonB);
            radioButtonC = findViewById(R.id.radioButtonC);
            radioButtonD = findViewById(R.id.radioButtonD);
            nastepne = findViewById(R.id.btnNastepne);


            radioButtons = new RadioButton[]{
                    radioButtonA,
                    radioButtonB,
                    radioButtonC,
                    radioButtonD
            };


            utworzPytanie();
            wypelnijWidokPytania(aktualnePytanie);

            nastepne.setOnClickListener(
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if (radioButtonA.isChecked() ||
                                    radioButtonB.isChecked() ||
                                    radioButtonC.isChecked() ||
                                    radioButtonD.isChecked()) {
                                if (aktualnePytanie < pytanieArrayList.size() - 1) {
                                    if (sprawdzOdpowiedz(aktualnePytanie)) {
                                        Toast.makeText(MainActivity.this,
                                                "Udzielono poprawnej odpowieszi",
                                                Toast.LENGTH_SHORT).show();
                                    } else {
                                        Toast.makeText(MainActivity.this,
                                                "Udzielono blednej odpowdzi",
                                                Toast.LENGTH_SHORT).show();
                                    }

                                    aktualnePytanie++;
                                    wypelnijWidokPytania(aktualnePytanie);
//                                Toast.makeText(MainActivity.this,
//                                        ""+radioGroup.getCheckedRadioButtonId()
//                                                +"\n"+R.id.btnNastepne,
//                                                Toast.LENGTH_SHORT
//                                ).show();
                                }

                            }
                        }
                    }
            );

        }

    private void utworzPytanie() {
            pytanieArrayList = new ArrayList<>();
            pytanieArrayList.add(
                    new Pytanie("system Android powstał o oparciu:",
                            "System Windows",
                            "System Linux",
                            "Mac OS",
                            "sostał napisany od zera",
                            1
                    )
            );

            pytanieArrayList.add(
                    new Pytanie(
                            "Kolejne wersje systemu Android mają czesto:",
                            "warzywo",
                            "owoc",
                            "ciastko",
                            "torta",
                            1
                    )
            );
            pytanieArrayList.add(
                    new Pytanie(
                            " w jakim jezyku nie programuje aplikcjach mobilnych",
                            "w javie",
                            "w kotlinie",
                            "w javascript",
                            "w sql",
                            2
                    )
            );

if(aktualnePytanie == 3) {
    popOdptxt.setText("liczba poprawnych odp wynosi ");
}
        }



        private void wypelnijWidokPytania(int ktorePytanie) {
            com.example.testwyboru.Pytanie aktualnePytanie = pytanieArrayList.get(ktorePytanie);
            tresc.setText(aktualnePytanie.getTrescPytania());
            for (int i = 0; i < radioButtons.length; i++) {
                radioButtons[i].setText(aktualnePytanie.getOdpowiedzi()[i]);
            }
        }


        private boolean sprawdzOdpowiedz(int ktorePytania) {
            int zaznaczona = -1;
            if (radioGroup.getCheckedRadioButtonId() == R.id.radioButtonA) {
                zaznaczona = 0;
            }
            if (radioGroup.getCheckedRadioButtonId() == R.id.radioButtonB) {
                zaznaczona = 1;
            } else if (radioGroup.getCheckedRadioButtonId() == R.id.radioButtonC) {
                zaznaczona = 2;
            } else if (radioGroup.getCheckedRadioButtonId() == R.id.radioButtonD) {
                zaznaczona = 3;
            }
            if (zaznaczona == pytanieArrayList.get(aktualnePytanie).getPoprawnaOdpowiedz()) {
                pytanieArrayList.get(aktualnePytanie).setCzyPoprawnieOdpowiedziano(true);
                return true;
            } else {
                pytanieArrayList.get(aktualnePytanie).setCzyPoprawnieOdpowiedziano(false);
                return false;
            }
        }


        private boolean SprawdzOdpowiedz2(int aktualnePytanie) {
            for (int i = 0; i < radioButtons.length; i++) {
                if (radioButtons[i].isChecked()) {
                    return pytanieArrayList.get(aktualnePytanie).sprawdzOdpowiedz(i);

                }
            }
            return false;
        }

    }



