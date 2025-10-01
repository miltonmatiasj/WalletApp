package controller

import android.os.Bundle
import android.widget.ListView
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.walletapp.R
import dao.TransactionDAO
import controller.TransactionAdapter
import java.text.NumberFormat
import java.util.Locale

class StatementActivity : AppCompatActivity() {

    private lateinit var transactionDAO: TransactionDAO
    private lateinit var lvStatement: ListView
    private lateinit var tvBalance: TextView
    private lateinit var rgFilter: RadioGroup

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_statement)

        transactionDAO = TransactionDAO(this)

        lvStatement = findViewById(R.id.lvStatement)
        tvBalance = findViewById(R.id.tvBalance)
        rgFilter = findViewById(R.id.rgFilter)

        rgFilter.setOnCheckedChangeListener { _, checkedId ->
            updateList(checkedId)
        }
    }

    override fun onResume() {
        super.onResume()
        updateList(rgFilter.checkedRadioButtonId)
        updateBalance()
    }

    private fun updateList(checkedId: Int) {
        val transactions = when (checkedId) {
            R.id.rbCredits -> transactionDAO.getCredits()
            R.id.rbDebits -> transactionDAO.getDebits()
            else -> transactionDAO.getAll()
        }
        lvStatement.adapter = TransactionAdapter(this, transactions)
    }

    private fun updateBalance() {
        val balance = transactionDAO.getBalance()
        val format = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
        tvBalance.text = "Saldo: ${format.format(balance)}"
    }
}