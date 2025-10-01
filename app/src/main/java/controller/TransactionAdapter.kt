package controller
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.example.walletapp.R
import model.Transaction
import java.text.NumberFormat
import java.util.Locale

class TransactionAdapter(context: Context, transactions: List<Transaction>) :
    ArrayAdapter<Transaction>(context, 0, transactions) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.list_item_transaction, parent, false)

        val transaction = getItem(position)
        val tvDescription = view.findViewById<TextView>(R.id.tvDescription)
        val ivType = view.findViewById<ImageView>(R.id.ivType)
        val tvValue = view.findViewById<TextView>(R.id.tvValue)

        if (transaction != null) {
            tvDescription.text = transaction.description

            val format = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
            tvValue.text = format.format(transaction.value)

            if (transaction.type == "CREDIT") {
                ivType.setImageResource(R.drawable.deposit)
                tvValue.setTextColor(ContextCompat.getColor(context, android.R.color.holo_green_dark))
            } else {
                ivType.setImageResource(R.drawable.withdrawal)
                tvValue.setTextColor(ContextCompat.getColor(context, android.R.color.holo_red_dark))
            }
        }
        return view
    }
}