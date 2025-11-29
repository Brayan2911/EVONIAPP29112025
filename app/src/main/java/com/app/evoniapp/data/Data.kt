package com.app.evoniapp.data

data class BudgetItemData(
    val eventName: String,
    val budget: String,
    val totalSpent: String,
    val toSpend: String,
    val note: String,
    val details: List<ExpenseItem>
)

data class ExpenseItem(
    val title: String,
    val description: String,
    val category: String,
    val total: String,
    val status: String
)

val sampleBudgets = listOf(
    BudgetItemData(
        eventName = "Boda.",
        budget = "5,000 MXN",
        totalSpent = "2,500 MXN",
        toSpend = "2,500 MXN",
        note = "Amigo de la novia.",
        details = listOf(
            ExpenseItem("Flores", "Rosas y lirios para la ceremonia.", "Decoración", "1,000 MXN", "Pagado"),
            ExpenseItem("Música", "DJ para la recepción.", "Entretenimiento", "1,500 MXN", "Pagado")
        )
    ),
    BudgetItemData(
        eventName = "XV años.",
        budget = "10,000 MXN",
        totalSpent = "7,000 MXN",
        toSpend = "3,000 MXN",
        note = "Amigo de la novia.",
        details = listOf(
            ExpenseItem("Salón", "Renta del salón de eventos.", "Lugar", "5,000 MXN", "Pagado"),
            ExpenseItem("Comida", "Catering para 100 personas.", "Comida", "2,000 MXN", "Pagado")
        )
    )
)

fun findBudgetByName(name: String?): BudgetItemData? {
    return sampleBudgets.find { it.eventName == name }
}
