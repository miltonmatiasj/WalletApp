package dao
import android.content.ContentValues
import android.content.Context
import db.DBHelper
import model.Transaction


class TransactionDAO(context: Context) {
    private val dbHelper = DBHelper(context)

    fun insert(transaction: Transaction) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DBHelper.COLUMN_TYPE, transaction.type)
            put(DBHelper.COLUMN_DESCRIPTION, transaction.description)
            put(DBHelper.COLUMN_VALUE, transaction.value)
        }
        db.insert(DBHelper.TABLE_TRANSACTIONS, null, values)
        db.close()
    }

    fun getAll(): List<Transaction> {
        return listTransactions(null, null)
    }

    fun getDebits(): List<Transaction> {
        return listTransactions("${DBHelper.COLUMN_TYPE} = ?", arrayOf("DEBIT"))
    }

    fun getCredits(): List<Transaction> {
        return listTransactions("${DBHelper.COLUMN_TYPE} = ?", arrayOf("CREDIT"))
    }

    fun getBalance(): Double {
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT SUM(CASE WHEN ${DBHelper.COLUMN_TYPE} = 'CREDIT' THEN ${DBHelper.COLUMN_VALUE} ELSE -${DBHelper.COLUMN_VALUE} END) FROM ${DBHelper.TABLE_TRANSACTIONS}", null)
        var balance = 0.0
        if (cursor.moveToFirst()) {
            balance = cursor.getDouble(0)
        }
        cursor.close()
        db.close()
        return balance
    }

    private fun listTransactions(selection: String?, selectionArgs: Array<String>?): List<Transaction> {
        val transactions = mutableListOf<Transaction>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(DBHelper.TABLE_TRANSACTIONS, null, selection, selectionArgs, null, null, null)

        while (cursor.moveToNext()) {
            val transaction = Transaction(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_ID)),
                type = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_TYPE)),
                description = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_DESCRIPTION)),
                value = cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_VALUE))
            )
            transactions.add(transaction)
        }
        cursor.close()
        db.close()
        return transactions
    }
}