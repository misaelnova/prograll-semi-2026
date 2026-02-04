package com.example.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
// 1. Enlazamos las variables con los IDs que creaste en el XML

        // 1. Enlazamos los componentes con su tipo correcto
        final EditText n1 = findViewById(R.id.et_num1);
        final EditText n2 = findViewById(R.id.et_num2);
        final TextView res = findViewById(R.id.tv_respuesta); // Cambiado a TextView
        Button btn = findViewById(R.id.btn_calcular);        // Cambiado a Button

        // 2. Programamos la acción
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String s1 = n1.getText().toString();
                    String s2 = n2.getText().toString();

                    if (!s1.isEmpty() && !s2.isEmpty()) {
                        double num1 = Double.parseDouble(s1);
                        double num2 = Double.parseDouble(s2);
                        double suma = num1 + num2;
                        res.setText("Resultado: " + suma);
                    } else {
                        res.setText("Ingresa ambos números");
                    }
                } catch (Exception e) {
                    res.setText("Error en los datos");
                }
            }
        });
    } //
}






















