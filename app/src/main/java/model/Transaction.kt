package com.oktav.cuanku.model

// Ini adalah wadah data untuk setiap transaksi
data class Transaction(
    val id: String,          // ID unik untuk setiap transaksi
    val description: String, // Contoh: "Makan Siang", "Gaji Bulanan"
    val amount: Double,      // Nominal uang (contoh: 15000.0)
    val type: String,        // "EXPENSE" (Pengeluaran) atau "INCOME" (Pemasukan)
    val category: String,    // "Makanan", "Transport", "Gaji"
    val date: String         // Tanggal transaksi
)
