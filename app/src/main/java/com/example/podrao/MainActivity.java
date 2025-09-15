package com.example.podrao;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private TextView total;
    private Button finalizar;
    private ArrayList<CheckBox> listaDeIngredientes = new ArrayList<>();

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

        total = findViewById(R.id.viewTotal);
        finalizar = findViewById(R.id.btnfinalizar);

        listaDeIngredientes.add(findViewById(R.id.paoGergelim));
        listaDeIngredientes.add(findViewById(R.id.paoPadrao));
        listaDeIngredientes.add(findViewById(R.id.hambArtesanal));
        listaDeIngredientes.add(findViewById(R.id.hambIndustrial));
        listaDeIngredientes.add(findViewById(R.id.molhoDaCasa));
        listaDeIngredientes.add(findViewById(R.id.maionese));
        listaDeIngredientes.add(findViewById(R.id.ketchup));
        listaDeIngredientes.add(findViewById(R.id.salada));
        listaDeIngredientes.add(findViewById(R.id.cebolaCaramelisada));

        finalizar.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                int precoTotal = 0;

                for(CheckBox ch : listaDeIngredientes)
                {
                    if(ch.isChecked())
                    {
                        switch(ch.getText().toString())
                        {
                            case "Pão padrão - 2 reais":
                            {
                                precoTotal += 2;
                                break;
                            }

                            case "Pão com gergelim - 3 reais":
                            {
                                precoTotal += 3;
                                break;
                            }

                            case "Hamburguer artesanal - 5 reais":
                            {
                                precoTotal += 5;
                                break;
                            }

                            case "Hamburguer industrializado - 3 reais":
                            {
                                precoTotal += 3;
                                break;
                            }

                            case "Molho da casa - 3 reais":
                            {
                                precoTotal += 3;
                                break;
                            }

                            case "Maionese - 2 reais":
                            {
                                precoTotal += 2;
                                break;
                            }

                            case "Salada - 5 reais":
                            {
                                precoTotal += 5;
                                break;
                            }

                            case "Ketchup - 2 reais":
                            {
                                precoTotal += 2;
                                break;
                            }

                            case "Cebola caramelisada - 5 reais":
                            {
                                precoTotal += 5;
                                break;
                            }
                        }
                    }
                }

                total.setText((String.valueOf(precoTotal)));
            }
        });
    }
}