package com.example.lab07
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.GridView
import android.widget.Toast
import kotlin.math.pow

class GridViewActivity : AppCompatActivity() {

    private lateinit var etStart: EditText
    private lateinit var etEnd: EditText
    private lateinit var etStep: EditText
    private lateinit var btnCalculate: Button
    private lateinit var btnExit: Button
    private lateinit var gridView: GridView
    private lateinit var btnGoToList: Button

    private val resultsList = mutableListOf<String>()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gridview)

        etStart = findViewById(R.id.et_start)
        etEnd = findViewById(R.id.et_end)
        etStep = findViewById(R.id.et_step)
        btnCalculate = findViewById(R.id.btn_calculate)
        btnExit = findViewById(R.id.btn_exit)
        gridView = findViewById(R.id.grid_view)
        btnGoToList = findViewById(R.id.btn_go_to_list)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, resultsList)
        gridView.adapter = adapter

        btnExit.setOnClickListener {
            finish()
        }

        btnCalculate.setOnClickListener {
            calculateAndDisplay()
        }

        btnGoToList.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    private fun calculateAndDisplay() {
        val startStr = etStart.text.toString()
        val endStr = etEnd.text.toString()
        val stepStr = etStep.text.toString()

        if (startStr.isEmpty() || endStr.isEmpty() || stepStr.isEmpty()) {
            Toast.makeText(this, "Всі поля заповніть!!", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val start = startStr.toDouble()
            val end = endStr.toDouble()
            val step = stepStr.toDouble()

            if (step <= 0) {
                Toast.makeText(this, "Крок повинен бути > 0", Toast.LENGTH_SHORT).show()
                return
            }
            if (start >= end) {
                Toast.makeText(this, "Початок повинен бути < кінця", Toast.LENGTH_SHORT).show()
                return
            }

            resultsList.clear()
            resultsList.add("X")
            resultsList.add("Y (X^2)")

            var x = start
            while (x <= end) {
                val y = x.pow(2)
                resultsList.add(String.format("%.2f", x))
                resultsList.add(String.format("%.2f", y))
                x += step
            }

            adapter.notifyDataSetChanged()

        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Помилка чисел", Toast.LENGTH_SHORT).show()
        }
    }
}