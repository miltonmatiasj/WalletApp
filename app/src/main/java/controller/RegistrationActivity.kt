package controller

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.walletapp.R
import dao.TransactionDAO
import model.Transaction

class RegistrationActivity : AppCompatActivity() {

    private lateinit var transactionDAO: TransactionDAO
    private lateinit var rgType: RadioGroup
    private lateinit var etDescription: EditText
    private lateinit var etValue: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)

        transactionDAO = TransactionDAO(this)

        rgType = findViewById(R.id.rgType)
        etDescription = findViewById(R.id.etDescription)
        etValue = findViewById(R.id.etValue)
    }

    fun saveTransaction(view: View) {
        val description = etDescription.text.toString()
        val valueStr = etValue.text.toString()

        if (description.isBlank() || valueStr.isBlank()) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
            return
        }

        val typeId = rgType.checkedRadioButtonId
        val type = if (typeId == R.id.rbCredit) "CREDIT" else "DEBIT"
        val value = valueStr.toDouble()

        val transaction = Transaction(type = type, description = description, value = value)
        transactionDAO.insert(transaction)

        Toast.makeText(this, "Transação salva!", Toast.LENGTH_SHORT).show()
        finish()
    }
}