package com.oktav.cuanku

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.oktav.cuanku.adapter.TransactionAdapter
import com.oktav.cuanku.model.Transaction
import com.oktav.cuanku.utils.formatRupiah
import com.oktav.cuanku.utils.SessionManager
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var transactionList: ArrayList<Transaction>
    private lateinit var adapter: TransactionAdapter

    // View Components
    private lateinit var tvTotalBalance: TextView
    private lateinit var tvIncome: TextView
    private lateinit var tvExpense: TextView

    // Peluncur Activity untuk Tambah Data
    private val addTransactionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            if (data != null) {
                val desc = data.getStringExtra("description") ?: ""
                val amount = data.getDoubleExtra("amount", 0.0)
                val type = data.getStringExtra("type") ?: "EXPENSE"
                val category = data.getStringExtra("category") ?: "Lainnya"
                val date = data.getStringExtra("date") ?: ""

                val newTransaction = Transaction(
                    id = System.currentTimeMillis().toString(),
                    description = desc,
                    amount = amount,
                    type = type,
                    category = category,
                    date = date
                )

                transactionList.add(0, newTransaction)
                adapter.notifyItemInserted(0)
                calculateBalance()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Inisialisasi View
        tvTotalBalance = findViewById(R.id.tvTotalBalance)
        tvIncome = findViewById(R.id.tvIncome)
        tvExpense = findViewById(R.id.tvExpense)
        val rvTransactions = findViewById<RecyclerView>(R.id.rvTransactions)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)
        val imgLogout = findViewById<ImageView>(R.id.imgLogout) // Pastikan ID ini ada di XML

        // 2. Setup Data & Adapter
        transactionList = arrayListOf()
        // loadDummyData() // Aktifkan jika ingin data palsu awal

        adapter = TransactionAdapter(transactionList)
        rvTransactions.layoutManager = LinearLayoutManager(this)
        rvTransactions.adapter = adapter

        calculateBalance()

        // 3. Tombol Tambah
        fabAdd.setOnClickListener {
            val intent = Intent(this, AddTransactionActivity::class.java)
            addTransactionLauncher.launch(intent)
        }

        // 4. Tombol Logout (Fitur Login)
        imgLogout.setOnClickListener {
            val session = SessionManager(this)
            session.logout()

            // Kembali ke Login & Hapus History Activity
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun calculateBalance() {
        var totalIncome = 0.0
        var totalExpense = 0.0

        for (item in transactionList) {
            if (item.type == "INCOME") {
                totalIncome += item.amount
            } else {
                totalExpense += item.amount
            }
        }

        val balance = totalIncome - totalExpense
        tvTotalBalance.text = formatRupiah(balance)
        tvIncome.text = formatRupiah(totalIncome)
        tvExpense.text = formatRupiah(totalExpense)
    }

    // Fungsi Dummy Data (Opsional)
    private fun loadDummyData() {
        transactionList.add(Transaction("1", "Gaji Awal", 5000000.0, "INCOME", "Gaji", "01 Jan 2026"))
        adapter.notifyDataSetChanged()
        calculateBalance()
    }
}
