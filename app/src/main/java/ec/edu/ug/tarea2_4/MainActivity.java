package ec.edu.ug.tarea2_4;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ToggleButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnRegistrar = findViewById(R.id.btnRegistrar);
        ToggleButton toggleModo = findViewById(R.id.toggleModo);
        ImageButton btnFoto = findViewById(R.id.btnFoto);

        // Botón Registrar
        btnRegistrar.setOnClickListener(v ->
                Toast.makeText(this,
                        "Registro enviado correctamente",
                        Toast.LENGTH_SHORT).show()
        );

        // ToggleButton modo oscuro
        toggleModo.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(this,
                        "Modo oscuro activado",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "Modo oscuro desactivado",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // ImageButton tomar foto
        btnFoto.setOnClickListener(v ->
                Toast.makeText(this,
                        "Abrir cámara para tomar foto",
                        Toast.LENGTH_SHORT).show()
        );
    }
}
