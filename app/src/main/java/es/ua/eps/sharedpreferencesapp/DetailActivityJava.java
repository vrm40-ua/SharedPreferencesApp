package es.ua.eps.sharedpreferencesapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.util.TypedValue;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class DetailActivityJava extends AppCompatActivity {

    private TextView tvTextoMostrado;
    private Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_java);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setTitle("SharedPreferences (Java)");

        tvTextoMostrado = findViewById(R.id.tvTextoMostrado);
        btnVolver = findViewById(R.id.btnVolver);

        loadAndApplyPreferences();

        btnVolver.setOnClickListener(v -> finish());
    }

    private void loadAndApplyPreferences() {
        // Usamos las constantes de MainActivityJava para acceder a las mismas preferencias
        SharedPreferences prefs = getSharedPreferences(MainActivityJava.PREFS_NAME, Context.MODE_PRIVATE);

        // Valores por defecto codificados en Base64
        String defaultTextBase64 = Base64.encodeToString("texto por defecto".getBytes(StandardCharsets.UTF_8), Base64.DEFAULT);
        String defaultSizeBase64 = Base64.encodeToString("32".getBytes(StandardCharsets.UTF_8), Base64.DEFAULT);

        String textoBase64 = prefs.getString(MainActivityJava.KEY_TEXT, defaultTextBase64);
        String tamanoBase64 = prefs.getString(MainActivityJava.KEY_TEXT_SIZE, defaultSizeBase64);

        String texto;
        int tamano;

        try {
            // Decodificamos los valores
            texto = new String(Base64.decode(textoBase64, Base64.DEFAULT), StandardCharsets.UTF_8);
            tamano = Integer.parseInt(new String(Base64.decode(tamanoBase64, Base64.DEFAULT), StandardCharsets.UTF_8));
        } catch (Exception e) {
            // Si algo falla (ej. valor nulo o malformado), usamos los valores por defecto
            e.printStackTrace();
            texto = "texto por defecto";
            tamano = 32;
        }

        // Aplicamos los valores a los TextViews
        tvTextoMostrado.setText(texto);
        tvTextoMostrado.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamano);
    }
}
