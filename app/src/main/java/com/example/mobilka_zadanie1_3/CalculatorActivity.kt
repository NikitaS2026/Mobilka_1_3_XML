package com.example.mobilka_zadanie1_3

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mobilka_zadanie1_3.databinding.ActivityCalculatorBinding

class CalculatorActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCalculatorBinding

    // Переменные для логики расчетов
    private var firstNum = 0.0
    private var currentOperator = ""
    private var isNewEntry = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculatorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // переворот экрана
        savedInstanceState?.let {
            binding.tvDisplay.text = it.getString("DISPLAY_TEXT")
            firstNum = it.getDouble("FIRST_NUM")
            currentOperator = it.getString("OPERATOR") ?: ""
            isNewEntry = it.getBoolean("IS_NEW")
        }

        //для кнопок с цифрами
        val onDigitClick = View.OnClickListener { v ->
            val digit = (v as Button).text.toString()
            if (isNewEntry) {
                binding.tvDisplay.text = digit
                isNewEntry = false
            } else {
                binding.tvDisplay.append(digit)
            }
        }

        val digitButtons = listOf(
            binding.btn0, binding.btn1, binding.btn2, binding.btn3,
            binding.btn4, binding.btn5, binding.btn6, binding.btn7,
            binding.btn8, binding.btn9
        )
        digitButtons.forEach { it.setOnClickListener(onDigitClick) }

        // (+, -, X, /)
        val onOperatorClick = View.OnClickListener { v ->
            val op = (v as Button).text.toString()
            val rawText = binding.tvDisplay.text.toString().filter { it.isDigit() || it == '.' }
            firstNum = rawText.toDoubleOrNull() ?: 0.0
            currentOperator = op
            isNewEntry = true
            // Показываем знак действия слева
            binding.tvDisplay.text = "$op "
        }

        binding.btnPlus.setOnClickListener(onOperatorClick)
        binding.btnMinus.setOnClickListener(onOperatorClick)
        binding.btnMul.setOnClickListener(onOperatorClick)
        binding.btnDiv.setOnClickListener(onOperatorClick)

        //логика кнопки РАВНО (=)
        binding.btnEq.setOnClickListener {
            val rawText = binding.tvDisplay.text.toString().filter { it.isDigit() || it == '.' }
            val secondNum = rawText.toDoubleOrNull() ?: 0.0

            val result = when (currentOperator) {
                "+" -> firstNum + secondNum
                "-" -> firstNum - secondNum
                "X" -> firstNum * secondNum
                "/" -> if (secondNum != 0.0) firstNum / secondNum else 0.0
                else -> secondNum
            }

            //убираем .0 у целых чисел
            val finalResult = if (result % 1 == 0.0) result.toLong().toString() else result.toString()
            binding.tvDisplay.text = finalResult
            isNewEntry = true
        }

        //кнопка стереть
        binding.btnC.setOnClickListener {
            binding.tvDisplay.text = "0"
            firstNum = 0.0
            currentOperator = ""
            isNewEntry = true
        }

        binding.btnNext.setOnClickListener {
            val intent = Intent(this, ConverterActivity::class.java)
            startActivity(intent)
        }
    }

    //сохранение состояния при перевороте
    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString("DISPLAY_TEXT", binding.tvDisplay.text.toString())
        outState.putDouble("FIRST_NUM", firstNum)
        outState.putString("OPERATOR", currentOperator)
        outState.putBoolean("IS_NEW", isNewEntry)
        super.onSaveInstanceState(outState)
    }
}