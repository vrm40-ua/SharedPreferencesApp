package es.ua.eps.sharedpreferencesapp

import android.content.Context
import android.os.Bundle
import android.util.Base64
import android.util.TypedValue
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class DetailActivity : AppCompatActivity() {

    private lateinit var tvTextoMostrado: TextView
    private lateinit var btnVolver: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "SharedPreferences (Kotlin)"

        tvTextoMostrado = findViewById(R.id.tvTextoMostrado)
        btnVolver = findViewById(R.id.btnVolver)

        loadAndApplyPreferences()

        btnVolver.setOnClickListener {
            finish() // Cierra esta actividad y vuelve a la anterior
        }
    }

    private fun loadAndApplyPreferences() {
        val prefs = getSharedPreferences(MainActivity.PREFS_NAME, Context.MODE_PRIVATE)

        // Decodificar desde Base64 con valores por defecto por si no existen
        val defaultTextBase64 = Base64.encodeToString("texto por defecto".toByteArray(), Base64.DEFAULT)
        val defaultSizeBase64 = Base64.encodeToString("32".toByteArray(), Base64.DEFAULT)

        val textoBase64 = prefs.getString(MainActivity.KEY_TEXT, defaultTextBase64)
        val tamanoBase64 = prefs.getString(MainActivity.KEY_TEXT_SIZE, defaultSizeBase64)

        // Asegurarnos de que los valores decodificados no son nulos
        val texto = if (textoBase64 != null) String(Base64.decode(textoBase64, Base64.DEFAULT)) else "texto por defecto"
        val tamano = if (tamanoBase64 != null) String(Base64.decode(tamanoBase64, Base64.DEFAULT)).toIntOrNull() ?: 32 else 32

        // Aplicar los valores a la vista
        tvTextoMostrado.text = texto
        tvTextoMostrado.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamano.toFloat())
    }
}
