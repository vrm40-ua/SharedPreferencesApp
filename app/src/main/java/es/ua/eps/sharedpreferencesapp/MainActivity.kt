package es.ua.eps.sharedpreferencesapp

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Base64
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {

    private lateinit var editTextTexto: EditText
    private lateinit var seekBarTamano: SeekBar
    private lateinit var tvTamanoLabel: TextView
    private lateinit var tvTextoActual: TextView
    private lateinit var tvTamanoActual: TextView
    private lateinit var btnAplicar: Button
    private lateinit var btnCerrar: Button
    private lateinit var btnSwitchToJava: ImageButton

    // Constantes para las claves de SharedPreferences
    companion object {
        const val PREFS_NAME = "MyPrefs"
        const val KEY_TEXT = "textValue"
        const val KEY_TEXT_SIZE = "textSize"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "SharedPreferences (Kotlin)"

        // Inicialización de vistas
        editTextTexto = findViewById(R.id.editTextTexto)
        seekBarTamano = findViewById(R.id.seekBarTamano)
        tvTamanoLabel = findViewById(R.id.labelTamano)
        tvTextoActual = findViewById(R.id.tvTextoActual)
        tvTamanoActual = findViewById(R.id.tvTamanoActual)
        btnAplicar = findViewById(R.id.btnAplicar)
        btnCerrar = findViewById(R.id.btnCerrar)
        btnSwitchToJava = findViewById(R.id.btnSwitchToJava)

        // Configurar listeners
        setupListeners()
    }

    override fun onResume() {
        super.onResume()
        // Cargar los datos guardados cada vez que la actividad se vuelve visible
        loadPreferences()
    }

    private fun setupListeners() {
        seekBarTamano.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                // El progreso va de 0 a 49, le sumamos 1 para que el tamaño sea de 1 a 50
                val tamano = progress + 1
                tvTamanoLabel.text = "Tamaño ($tamano/50)"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        btnAplicar.setOnClickListener {
            savePreferences()
            val intent = Intent(this, DetailActivity::class.java)
            startActivity(intent)
        }

        btnCerrar.setOnClickListener {
            finish()
        }

        btnSwitchToJava.setOnClickListener {
            val intent = Intent(this, MainActivityJava::class.java)
            startActivity(intent)
        }
    }

    private fun savePreferences() {
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
        val texto = editTextTexto.text.toString()
        val tamano = seekBarTamano.progress + 1

        // Codificar en Base64
        val textoBase64 = Base64.encodeToString(texto.toByteArray(), Base64.DEFAULT)
        val tamanoBase64 = Base64.encodeToString(tamano.toString().toByteArray(), Base64.DEFAULT)

        prefs.putString(KEY_TEXT, textoBase64)
        prefs.putString(KEY_TEXT_SIZE, tamanoBase64)
        prefs.apply()
    }

    private fun loadPreferences() {
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        // Decodificar desde Base64
        val textoBase64 = prefs.getString(KEY_TEXT, Base64.encodeToString("texto por defecto".toByteArray(), Base64.DEFAULT))
        val tamanoBase64 = prefs.getString(KEY_TEXT_SIZE, Base64.encodeToString("32".toByteArray(), Base64.DEFAULT))

        val texto = String(Base64.decode(textoBase64, Base64.DEFAULT))
        val tamano = String(Base64.decode(tamanoBase64, Base64.DEFAULT)).toIntOrNull() ?: 32

        // Actualizar la UI con los valores cargados
        editTextTexto.setText(texto)
        seekBarTamano.progress = tamano - 1
        tvTamanoLabel.text = "Tamaño ($tamano/50)"
        tvTextoActual.text = "Texto: $texto"
        tvTamanoActual.text = "Tamaño: $tamano"
    }
}
