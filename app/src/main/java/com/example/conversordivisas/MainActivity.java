package com.example.conversordivisas;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText etPesos;
    private TextView tvDolar, tvEuro, tvLibra, tvError;
    private Button btnConvertir;

    // Tipos de cambio (aproximados)
    private static final double TIPO_CAMBIO_DOLAR = 0.058;  // 1 MXN = 0.058 USD
    private static final double TIPO_CAMBIO_EURO = 0.054;   // 1 MXN = 0.054 EUR
    private static final double TIPO_CAMBIO_LIBRA = 0.046;  // 1 MXN = 0.046 GBP

    private DecimalFormat formato = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPesos = findViewById(R.id.etPesos);
        tvDolar = findViewById(R.id.tvDolar);
        tvEuro = findViewById(R.id.tvEuro);
        tvLibra = findViewById(R.id.tvLibra);
        tvError = findViewById(R.id.tvError);
        btnConvertir = findViewById(R.id.btnConvertir);

        btnConvertir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertirDivisas();
            }
        });
    }

    private void convertirDivisas() {
        tvError.setText("");

        if (etPesos.getText().toString().trim().isEmpty()) {
            tvError.setText("❌ Ingresa una cantidad en pesos mexicanos");
            return;
        }

        try {
            double pesos = Double.parseDouble(etPesos.getText().toString().trim());

            if (pesos < 0) {
                tvError.setText("❌ La cantidad no puede ser negativa");
                return;
            }

            double dolares = pesos * TIPO_CAMBIO_DOLAR;
            double euros = pesos * TIPO_CAMBIO_EURO;
            double libras = pesos * TIPO_CAMBIO_LIBRA;

            tvDolar.setText("$" + formato.format(dolares) + " USD");
            tvEuro.setText("€" + formato.format(euros) + " EUR");
            tvLibra.setText("£" + formato.format(libras) + " GBP");

            Toast.makeText(this, "✅ Conversión exitosa", Toast.LENGTH_SHORT).show();

        } catch (NumberFormatException e) {
            tvError.setText("❌ Formato de número inválido");
        }
    }
}