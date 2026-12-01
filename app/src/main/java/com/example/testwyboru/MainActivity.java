package com.example.testwyboru;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Pytanie> pytanieArrayList = new ArrayList<>();
private int aktpytanie =0;
    private RadioGroup radioGroup;
    private TextView tresc;

    private RadioButton radioButton,radioButtonA,radioButtonB,radioButtonC,radioButtonD;

    private Button buttonnext;
    RadioButton[] radioButtons;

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

        tresc = findViewById(R.id.text1);
        radioGroup = findViewById(R.id.radiogroup);
        radioButtonA = findViewById(R.id.radioButton);
        radioButtonB = findViewById(R.id.radioButton2);
        radioButtonC = findViewById(R.id.radioButton3);
        radioButtonD = findViewById(R.id.radioButton4);
        buttonnext = findViewById(R.id.button);
        radioButtons = new RadioButton[]{
                radioButtonA,
                radioButtonB,
                radioButtonC,
                radioButtonD
        };
utworzPytanie();
wypelnijWidokPytanie(0);
buttonnext.setOnClickListener(
        new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(aktpytanie < pytanieArrayList.size()-1) {
                    aktpytanie++;
                    wypelnijWidokPytanie(aktpytanie);
                }
            }
        }
);
    }

    private  void utworzPytanie() {
        pytanieArrayList.add(
                new Pytanie("system andrid powstal o oparciu: ",
                        1,
                        "System Linux",
                        "system os",
                        "zostal naousany id s=zera",
                        "mac os"));
                pytanieArrayList.add(
                new Pytanie(
                        "kolejne wer systemu androud maja:",
                        1,
                        "warzywo",
                        "owoc",
                        "torta",
                        "malina"));
                pytanieArrayList.add(
                new Pytanie(
                        "w jakim nie progamue mol:",
                        2,
                        "java",
                        "html",
                        "sql",
                        "kotlin"
                )
                );
    }


    private void wypelnijWidokPytanie(int ktorePytanie){
        Pytanie aktpytanie = pytanieArrayList.get(ktorePytanie);
        tresc.setText(aktpytanie.getTrescpyt());
        for(int i =0; i < radioButtons.length; i++) {
            radioButtons[i].setText(aktpytanie.getOdp()[i]);
        }
    }

}
