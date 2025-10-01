package model

data class Transaction(
    val id: Int = 0,
    val type: String,
    val description: String,
    val value: Double
)