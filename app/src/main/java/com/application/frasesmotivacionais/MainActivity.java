package com.application.frasesmotivacionais;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView frases;
    private Button gerarFrases;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        frases = findViewById(R.id.frases);
        gerarFrases = findViewById(R.id.gerarFrases);

        gerarFrases.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String[] motiva = {"Calma, é aos poucos que a vida vai dando certo",
                        "A persistencia é o caminho do sucesso",
                        "O sucesso é a soma de pequenos esforços repetidos dia após dia",
                        "A sabedoria chega nas horas mais desafiadoras",
                        "A pratica é a maior aliada do progrsso",
                        "O amor quebra todas as barreiras",
                        "O sucesso é a soma de pequenos esforços repetidos dia após dia",
                        "Se você faz o que sempre fez, irá receberá o que sempre obteve",
                        "Você é o responsável pelo seu próprio caminho"
                };

                Random aleatorio = new Random();
                int numeroAleatorio = aleatorio.nextInt(motiva.length);

                frases.setText(motiva[numeroAleatorio]);

            }
        });
    }
}
