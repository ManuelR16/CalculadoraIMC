package com.example.calculadoraimc;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final double PESO_BAJO = 18.5;
    private static final double PESO_NORMAL = 25.0;
    private static final double PESO_SOBREPESO = 30.0;

    private EditText peso;
    private EditText altura;
    private Button btnCalcular;
    private TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        peso = findViewById(R.id.peso);
        altura = findViewById(R.id.altura);
        btnCalcular = findViewById(R.id.btn_calcular);
        resultado = findViewById(R.id.resultado);

        btnCalcular.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                calcularIMC();
            }
        });
    }

    private void calcularIMC(){
        String pesoTexto = peso.getText().toString();
        String alturaTexto = altura.getText().toString();

        double pesoKg = Double.parseDouble(pesoTexto);
        double alturaCm = Double.parseDouble(alturaTexto);

        double alturaM = alturaCm / 100;
        double imc = pesoKg / (alturaM * alturaM);

        String categoria = obtenerCategoria(imc);

        String textoResultado = String.format("IMC: %.2f\n\n%s", imc, categoria);
        resultado.setText(textoResultado);
    }
    private String obtenerCategoria(double imc){
        if(imc < PESO_BAJO){
            return "Peso inferior al normal\nMenos de " + PESO_BAJO;
        }else if(imc >= PESO_BAJO && imc < PESO_NORMAL){
            return "Normal\n" + PESO_BAJO + " - " + (PESO_NORMAL - 0.1);
        }else if(imc >= PESO_NORMAL && imc < PESO_SOBREPESO){
            return "Peso superior al normal\n" + PESO_NORMAL + " - " + (PESO_SOBREPESO - 0.1);
        }else{
            return "Obesidad\nMás de " + PESO_SOBREPESO;
        }
    }
}