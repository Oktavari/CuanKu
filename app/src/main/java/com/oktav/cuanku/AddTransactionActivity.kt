package com.oktav.cuanku

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AddTransactionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_transaction)

        val etDescription = findViewById<TextInputEditText>(R.id.etDescription)
        val etAmount = findViewById<TextInputEditText>(R.id.etAmount)
        val rgType = findViewById<RadioGroup>(R.id.rgType)
        val spinnerCategory = findViewById<Spinner>(R.id.spinnerCategory)
        val btnSave = findViewById<Button>(R.id.btnSave)

        // Setup Spinner Kategori
        val categories = arrayOf("Makanan", "Transport", "Gaji", "Belanja", "Tagihan", "Lainnya")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)
        spinnerCategory.adapter = adapter

        btnSave.setOnClickListener {
            val description = etDescription.text.toString()
            val amountStr = etAmount.text.toString()

            if (description.isEmpty() || amountStr.isEmpty()) {
                Toast.makeText(this, "Harap isi semua data!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Ambil Tipe (Income/Expense)
            val selectedId = rgType.checkedRadioButtonId
            val radioButton = findViewById<RadioButton>(selectedId)
            val type = if (radioButton.text == "Pemasukan") "INCOME" else "EXPENSE"

            // Ambil Tanggal Hari Ini
            val currentDate = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())

            // Kirim Data Balik ke MainActivity
            val resultIntent = Intent()
            resultIntent.putExtra("description", description)
            resultIntent.putExtra("amount", amountStr.toDouble())
            resultIntent.putExtra("type", type)
            resultIntent.putExtra("category", spinnerCategory.selectedItem.toString())
            resultIntent.putExtra("date", currentDate)

            setResult(Activity.RESULT_OK, resultIntent)
            finish() // Tutup halaman ini
        }
    }
}
