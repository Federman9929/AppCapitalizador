package com.example.capitalizacion;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText etCapital, etInteres, etMeses;
    private TextView tvResultado;
    private Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCapital = findViewById(R.id.etCapital);
        etInteres = findViewById(R.id.etInteres);
        etMeses = findViewById(R.id.etMeses);
        tvResultado = findViewById(R.id.tvResultado);
        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                procesarCapitalizacion();
            }
        });
    }

    private void procesarCapitalizacion() {
        try {
            double capital = Double.parseDouble(etCapital.getText().toString());
            double interes = Double.parseDouble(etInteres.getText().toString());
            int meses = Integer.parseInt(etMeses.getText().toString());

            // Validación de rango de interés (1 a 6)
            if (interes < 1 || interes > 6) {
                Toast.makeText(this, "El interés debe estar entre 1 y 6", Toast.LENGTH_SHORT).show();
                return;
            }

            // Instancia del objeto siguiendo el paradigma POO
            Capitalizador miInversion = new Capitalizador(capital, interes, meses);
            double resultado = miInversion.calcularResultado();

            // Formateo de moneda para mostrar el resultado
            DecimalFormat df = new DecimalFormat("$#,###.##");
            tvResultado.setText("Resultado final: " + df.format(resultado));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show();
        }
    }
}