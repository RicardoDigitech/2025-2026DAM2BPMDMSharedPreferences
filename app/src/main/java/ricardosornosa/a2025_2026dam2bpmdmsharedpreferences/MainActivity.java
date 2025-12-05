package ricardosornosa.a2025_2026dam2bpmdmsharedpreferences;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ricardosornosa.a2025_2026dam2bpmdmsharedpreferences.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        sp = getSharedPreferences(Constantes.PERSONAS, MODE_PRIVATE);

        // CREATE Y UPDATE - Guardar datos
        binding.btnGuardarMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = binding.txtNombreMain.getText().toString();
                int edad = Integer.parseInt(binding.txtEdadMain.getText().toString());

                SharedPreferences.Editor editor = sp.edit();
                editor.putString(Constantes.NOMBRE, nombre);
                editor.putInt(Constantes.EDAD, edad);
                editor.apply();
            }
        });

        // READ - Cargar datos
        String nombre = sp.getString(Constantes.NOMBRE, "");
        int edad = sp.getInt(Constantes.EDAD, -1);

        if (!nombre.isEmpty()) {
            binding.txtNombreMain.setText(nombre);
        }

        if (edad != -1) {
            binding.txtEdadMain.setText(String.valueOf(edad));
        }

        // DELETE - Borrar datos
        binding.btnBorrarMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sp.edit();
                editor.clear();
                editor.apply();
                binding.txtNombreMain.setText("");
                binding.txtEdadMain.setText("");
            }
        });

        binding.btnBorrarNombreMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sp.edit();
                editor.remove(Constantes.NOMBRE);
                editor.apply();
                binding.txtNombreMain.setText("");
            }
        });

        binding.btnBorrarEdadMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sp.edit();
                editor.remove(Constantes.EDAD);
                editor.apply();
                binding.txtEdadMain.setText("");
            }
        });
    }
}