package com.oktav.cuanku.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.oktav.cuanku.R
import com.oktav.cuanku.model.Transaction
import com.oktav.cuanku.utils.formatRupiah

class TransactionAdapter(private val transactionList: List<Transaction>) :
    RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {

    class TransactionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDescription: TextView = view.findViewById(R.id.tvDescription)
        val tvDate: TextView = view.findViewById(R.id.tvDate)
        val tvAmount: TextView = view.findViewById(R.id.tvAmount)
        val imgType: ImageView = view.findViewById(R.id.imgType)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaction, parent, false)
        return TransactionViewHolder(view)
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        val transaction = transactionList[position]

        holder.tvDescription.text = transaction.description
        holder.tvDate.text = transaction.date

        // Logika Warna & Icon (Merah/Hijau)
        if (transaction.type == "INCOME") {
            holder.tvAmount.text = "+ ${formatRupiah(transaction.amount)}"
            holder.tvAmount.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.income_green))
            holder.imgType.setImageResource(R.drawable.ic_income)
            holder.imgType.setColorFilter(ContextCompat.getColor(holder.itemView.context, R.color.income_green))
        } else {
            holder.tvAmount.text = "- ${formatRupiah(transaction.amount)}"
            holder.tvAmount.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.expense_red))
            holder.imgType.setImageResource(R.drawable.ic_expense)
            holder.imgType.setColorFilter(ContextCompat.getColor(holder.itemView.context, R.color.expense_red))
        }
    }

    override fun getItemCount(): Int = transactionList.size
}
