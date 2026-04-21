package com.example.icetask5

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val studentMarks = arrayOf(58, 90, 29, 45, 72, 38, 81, 67, 44, 33)
    private val PASS_THRESHOLD = 50

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnCheck = findViewById<Button>(R.id.btnCheck)
        val txtResults = findViewById<TextView>(R.id.txtResults)

        btnCheck.setOnClickListener {
            txtResults.text = analyzeMarks()
        }
    }

    private fun getAverage(marks: Array<Int>): Double {
        var total = 0
        for (mark in marks) {
            total += mark
        }
        return total.toDouble() / marks.size
    }

    private fun analyzeMarks(): String {

        var passCount = 0
        var failCount = 0
        var highest = studentMarks[0]
        var lowest = studentMarks[0]

        var resultText = " Student Marks:\n\n"

        for (mark in studentMarks) {

            if (mark > highest) highest = mark
            if (mark < lowest) lowest = mark

            if (mark >= PASS_THRESHOLD) {
                resultText += "$mark PASS\n"
                passCount++
            } else {
                resultText += "$mark FAIL\n"
                failCount++
            }
        }

        val average = getAverage(studentMarks)

        resultText += "\nStatistics:\n"
        resultText += "Pass: $passCount\n"
        resultText += "Fail: $failCount\n"
        resultText += "Highest: $highest\n"
        resultText += "Lowest: $lowest\n"
        resultText += "Average: %.2f".format(average)

        return resultText
    }
}




























