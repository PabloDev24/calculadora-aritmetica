package org.utl.dsm504.calculadoraaritmetica;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.fragment.app.FragmentActivity;

/*
 * Main Activity class that loads {@link SegundoActivity}.
 */
public class MainActivity2 extends FragmentActivity {

    // Delaramaos variables
    private Button btnRegresar;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.main_browse_fragment, new SegundoActivity())
                    .commitNow();

            //Hcamos las referencias de las varibles
            btnRegresar= findViewById(R.id.btnRegresar);

            btnRegresar.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity2.this, MainActivity.class);
                //Inicializamos el evento onclick
                startActivity(intent);

            });
        }
    }
}