package es.ua.eps.sharedpreferencesapp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;

public class MainActivityJava extends AppCompatActivity {

    private EditText editTextTexto;
    private SeekBar seekBarTamano;
    private TextView tvTamanoLabel;
    private TextView tvTextoActual;
    private TextView tvTamanoActual;
    private Button btnAplicar;
    private Button btnCerrar;
    private ImageButton btnSwitchToKotlin;

    // Las mismas constantes que en la clase de Kotlin
    public static final String PREFS_NAME = "MyPrefs";
    public static final String KEY_TEXT = "textValue";
    public static final String KEY_TEXT_SIZE = "textSize";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_java);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setTitle("SharedPreferences (Java)");

        // Inicialización de vistas
        editTextTexto = findViewById(R.id.editTextTexto);
        seekBarTamano = findViewById(R.id.seekBarTamano);
        tvTamanoLabel = findViewById(R.id.labelTamano);
        tvTextoActual = findViewById(R.id.tvTextoActual);
        tvTamanoActual = findViewById(R.id.tvTamanoActual);
        btnAplicar = findViewById(R.id.btnAplicar);
        btnCerrar = findViewById(R.id.btnCerrar);
        btnSwitchToKotlin = findViewById(R.id.btnSwitchToKotlin);

        // Configurar listeners
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Cargar las preferencias cada vez que la actividad es visible
        loadPreferences();
    }

    private void setupListeners() {
        seekBarTamano.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int tamano = progress + 1;
                tvTamanoLabel.setText(String.format(Locale.getDefault(), "Tamaño (%d/50)", tamano));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        btnAplicar.setOnClickListener(v -> {
        savePreferences();
        Intent intent = new Intent(this, DetailActivityJava.class);
        startActivity(intent);
    });

        btnCerrar.setOnClickListener(v -> finish());

        btnSwitchToKotlin.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        });

    }

    private void savePreferences() {
        SharedPreferences.Editor prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit();
        String texto = editTextTexto.getText().toString();
        int tamano = seekBarTamano.getProgress() + 1;

        // Codificar en Base64
        String textoBase64 = Base64.encodeToString(texto.getBytes(StandardCharsets.UTF_8), Base64.DEFAULT);
        String tamanoBase64 = Base64.encodeToString(String.valueOf(tamano).getBytes(StandardCharsets.UTF_8), Base64.DEFAULT);

        prefs.putString(KEY_TEXT, textoBase64);
        prefs.putString(KEY_TEXT_SIZE, tamanoBase64);
        prefs.apply();
    }

    private void loadPreferences() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // Valores por defecto codificados
        String defaultTextBase64 = Base64.encodeToString("texto por defecto".getBytes(StandardCharsets.UTF_8), Base64.DEFAULT);
        String defaultSizeBase64 = Base64.encodeToString("32".getBytes(StandardCharsets.UTF_8), Base64.DEFAULT);

        String textoBase64 = prefs.getString(KEY_TEXT, defaultTextBase64);
        String tamanoBase64 = prefs.getString(KEY_TEXT_SIZE, defaultSizeBase64);

        String texto;
        int tamano;

        try {
            texto = new String(Base64.decode(textoBase64, Base64.DEFAULT), StandardCharsets.UTF_8);
            tamano = Integer.parseInt(new String(Base64.decode(tamanoBase64, Base64.DEFAULT), StandardCharsets.UTF_8));
        } catch (Exception e) {
            texto = "texto por defecto";
            tamano = 32;
        }

        // Actualizar UI
        editTextTexto.setText(texto);
        seekBarTamano.setProgress(tamano - 1);
        tvTamanoLabel.setText(String.format(Locale.getDefault(), "Tamaño (%d/50)", tamano));
        tvTextoActual.setText("Texto: " + texto);
        tvTamanoActual.setText("Tamaño: " + tamano);
    }
}
