package com.example.mobilka_zadanie1_3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mobilka_zadanie1_3.databinding.ActivityConverterBinding
import kotlin.math.PI

class ConverterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityConverterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityConverterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //градусы в радианы
        binding.btnCalcGrad.setOnClickListener {
            val input = binding.etGrad.text.toString().toDoubleOrNull() ?: 0.0
            val result = input * PI / 180
            binding.etRad.setText("%.4f".format(result))
        }

        // 1 км = 0.62 мили
        binding.btnCalcKm.setOnClickListener {
            val input = binding.etKm.text.toString().toDoubleOrNull() ?: 0.0
            binding.etMiles.setText("%.2f".format(input * 0.62))
        }

        // 1 м = 3.28 фута
        binding.btnCalcM.setOnClickListener {
            val input = binding.etM.text.toString().toDoubleOrNull() ?: 0.0
            binding.etFeet.setText("%.2f".format(input * 3.28))
        }

        //Дес в HEX
        binding.btnCalcHex.setOnClickListener {
            val textValue = binding.etDec1.text.toString()
            if (textValue.isNotEmpty()) {
                val num = textValue.toInt() // используем .toInt() по ТЗ
                binding.etHex.setText(Integer.toHexString(num).uppercase()) // по ТЗ
            }
        }

        // Дес  BIN
        binding.btnCalcBin.setOnClickListener {
            val textValue = binding.etDec2.text.toString()
            if (textValue.isNotEmpty()) {
                val num = textValue.toInt()
                binding.etBin.setText(Integer.toBinaryString(num).uppercase())
            }
        }

        // Кнопка калькулятор
        binding.btnToCalc.setOnClickListener {
            finish()
        }
    }
}