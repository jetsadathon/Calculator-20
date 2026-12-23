package com.example.calculator_20

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView
    private var current = ""
    private var operator = ""
    private var firstNumber = 0.0
    private var secondNumber = 0.0
    private var result = 0.0
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        display = findViewById(R.id.txtDisplay)

        // Number buttons 0-9
        val numberButtons = listOf(
            R.id.btnZero to "0",
            R.id.btnOne to "1",
            R.id.btnTwo to "2",
            R.id.btnThree to "3",
            R.id.btnFour to "4",
            R.id.btnFive to "5",
            R.id.btnSix to "6",
            R.id.btnSeven to "7",
            R.id.btnEight to "8",
            R.id.btnNine to "9",
        )

        for ((id, value) in numberButtons) {
            findViewById<Button>(id).setOnClickListener { numberClicked(value) }
        }

        // Operator buttons
        findViewById<Button>(R.id.btnPlus).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.btnX).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorClicked("/") }
        findViewById<Button>(R.id.btnMod).setOnClickListener { operatorClicked("%") }
        // Action buttons
        findViewById<Button>(R.id.btnEqual).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnAc).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btnDel).setOnClickListener { deleteChar() }
        findViewById<Button>(R.id.btnPoint).setOnClickListener { addDot() }
        findViewById<Button>(R.id.btnMP).setOnClickListener { toggleSign() }

    }

    private fun numberClicked(value: String) {
        if (isNewOperation) {
            current = ""
            isNewOperation = false
        }
        current += value
        display.text = current
    }
    //เมื่อกดปุ่มเครื่องหมาย
    private fun operatorClicked(op: String) {
        if (current.isNotEmpty()) {
            firstNumber = current.toDouble()
            operator = op
            current = ""
        }
    }
    //เมื่อกดปุ่มคำนวน =
    private fun calculateResult() {
        if (current.isNotEmpty() && operator.isNotEmpty()) {
            secondNumber = current.toDoubleOrNull() ?: 0.0
            result = when (operator) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
                "%" -> firstNumber % secondNumber
                else -> 0.0
            }
            if (result.isNaN()) {
                display.text = "Cannot divide by zero"
                current = ""
            } else {
                val resultText = if (result % 1 == 0.0 && !result.isInfinite()) {
                    result.toLong().toString()
                } else {
                    result.toString()
                }
                display.text = resultText
                current = resultText
            }
            isNewOperation = true
        }
    }

    private fun clearAll() {
        current = ""
        operator = ""
        firstNumber = 0.0
        secondNumber = 0.0
        result = 0.0
        display.text = "0"
        isNewOperation = true
    }

    private fun addDot() {
        if (isNewOperation) {
            current = "0"
            isNewOperation = false
        }
        if (!current.contains(".")) {
            if (current.isEmpty()) current = "0"
            current += "."
            display.text = current
        }
    }

    private fun toggleSign() {
        if (current.isNotEmpty() && current != "0") {
            current = if (current.startsWith("-")) {
                current.substring(1)
            } else {
                "-$current"
            }
            display.text = current
        }
    }

    private fun deleteChar() {
        if (current.isNotEmpty() && !isNewOperation) {
            current = current.dropLast(1)
            if (current.isEmpty() || current == "-") {
                current = ""
                display.text = "0"
            } else {
                display.text = current
            }
        }
    }
}