package com.example.leideohm

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtResistencia = findViewById<EditText>(R.id.edt_Resistencia)
        val edtCorrente = findViewById<EditText>(R.id.edt_Corrente)
        val txtResultado = findViewById<TextView>(R.id.txt_Resultado)
        val btnCalcular = findViewById<Button>(R.id.btn_Calcular)

        btnCalcular.setOnClickListener {

            if (edtResistencia.text.isEmpty() || edtCorrente.text.isEmpty()) {
                Toast.makeText(this, "Digite R e I", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val resistencia = edtResistencia.text.toString().toDouble()
            val corrente = edtCorrente.text.toString().toDouble()

            val tensao = resistencia * corrente

            txtResultado.text = "Tensão (V) = $tensao Volts"
        }
    }
}