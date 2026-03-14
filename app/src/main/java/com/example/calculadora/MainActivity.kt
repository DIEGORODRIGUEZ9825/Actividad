package com.example.calculadora

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculadora.databinding.ActivityMainBinding
import java.math.BigDecimal

class MainActivity : AppCompatActivity() {

    lateinit var txtNumeroUno: EditText
    lateinit var txtNumeroDos: EditText
    lateinit var lnbResultado: TextView
    lateinit var btnSumar: Button
    lateinit var btnRestar: Button
    lateinit var btnMultiplicar: Button

    lateinit var btnDividir: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val vinculo = ActivityMainBinding.inflate(layoutInflater)
        txtNumeroUno = vinculo.TxtDatouno
        txtNumeroDos = vinculo.TxtDatoDos
        lnbResultado = vinculo.LbnCalculo
        btnSumar = vinculo.btnSumar
        btnRestar = vinculo.btnRestar
        btnMultiplicar = vinculo.btnMultiplicar
        btnDividir = vinculo.btnDividir


        btnSumar.setOnClickListener { view ->
            sumarDatos(view)
        }

        btnRestar.setOnClickListener { view ->
            restarDatos(view)
        }

        btnMultiplicar.setOnClickListener { view ->
            MultiplicarDatos(view)
        }

        btnDividir.setOnClickListener { view ->
            DividirDatos(view)
        }




        setContentView(vinculo.root)

    }

    fun sumarDatos(view: View) {
        val resultado = txtNumeroUno.text.toString().toBigDecimal() +
                txtNumeroDos.text.toString().toBigDecimal()

        lnbResultado.setText(resultado.toString())
    }

    fun restarDatos(view: View) {
        val resultado = txtNumeroUno.text.toString().toBigDecimal() -
                txtNumeroDos.text.toString().toBigDecimal()

        lnbResultado.setText(resultado.toString())
    }

    fun MultiplicarDatos(view: View) {
        val resultado = txtNumeroUno.text.toString().toBigDecimal() *
                txtNumeroDos.text.toString().toBigDecimal()

        lnbResultado.setText(resultado.toString())
    }

    fun DividirDatos(view: View) {
        if (txtNumeroDos.text.toString().toBigDecimal() != BigDecimal.ZERO) {

            val resultado = txtNumeroUno.text.toString().toBigDecimal() /
                    txtNumeroDos.text.toString().toBigDecimal()

            lnbResultado.setText(resultado.toString())
        } else {
            lnbResultado.setText("Operacion Invalida")
        }
    }
}