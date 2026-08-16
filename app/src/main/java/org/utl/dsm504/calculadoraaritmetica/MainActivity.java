package org.utl.dsm504.calculadoraaritmetica;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Declarar variables
    private EditText etxtNumero;
    private Button btnSuma, btnResta, btnMultiplica, btnDivide, btnOpera;
    private double numero1 = 0.0;
    private double numero2 = 0.0;
    private String operacion = "";

    //button siguiente para el activity 2
    private  Button btnSiguiente, btnUtl;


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

        // Hacemos las refencias de las variables con los componentes del Activiti
        etxtNumero = findViewById(R.id.etxtNumero);
        btnSuma = findViewById(R.id.btnSuma);
        btnResta = findViewById(R.id.btnResta);
        btnMultiplica = findViewById(R.id.btnMultiplica);
        btnDivide = findViewById(R.id.btnDivide);
        btnOpera = findViewById(R.id.btnOpera);
        btnSiguiente = findViewById(R.id.btnSiguiente);
        btnUtl= findViewById(R.id.btnUtl);

        btnUtl.setOnClickListener(v ->{
            // En MainActivity.java

            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.utleon.edu.mx/"));

            startActivity(intent);

        });

        btnSiguiente.setOnClickListener(v ->{
            //Mandamos a llamar el metodo intent para que mande a llamar al hacer click
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);

            //Se inicializa
            startActivity(intent);
        });

        btnSuma.setOnClickListener(v -> {
            operacion = "+";
            numero1 = Double.parseDouble(etxtNumero.getText().toString());
            etxtNumero.setText("");
        });

        btnResta.setOnClickListener(v -> {
            operacion = "-";
            numero1 = Double.parseDouble(etxtNumero.getText().toString());
            etxtNumero.setText("");
        });

        btnMultiplica.setOnClickListener(v -> {
            operacion = "*";
            numero1 = Double.parseDouble(etxtNumero.getText().toString());
            etxtNumero.setText("");
        });

        btnDivide.setOnClickListener(v -> {
            operacion = "/";
            numero1 = Double.parseDouble(etxtNumero.getText().toString());
            etxtNumero.setText("");
        });

        btnOpera.setOnClickListener(v -> {
            numero2 = Double.parseDouble(etxtNumero.getText().toString());
            double resultado = 0.0;

            
            switch (operacion) {
                case "+":
                    resultado = numero1 + numero2;
                    break;
                case "-":
                    resultado = numero1 - numero2;
                    break;
                case "*":
                    resultado = numero1 * numero2;
                    break;
                case "/":
                    if (numero2 != 0) {
                        resultado = numero1 / numero2;
                    } else {
                        Toast.makeText(MainActivity.this, "Error: División por cero", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    break;
                default:
                    Toast.makeText(MainActivity.this, "Operación no válida", Toast.LENGTH_SHORT).show();
                    return;
            }

            etxtNumero.setText(String.valueOf(resultado));
        });


    }

}