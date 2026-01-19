package ru.mrtk

fun main() {
    println("=== Test skidok v muzykalnom magazine ===")

    val testCases = listOf(
        Triple(500, 1000, false),
        Triple(500, 1000, true),
        Triple(5000, 1000, false),
        Triple(5000, 1000, true),
        Triple(15000, 1000, false),
        Triple(15000, 1000, true),
        Triple(15000, 2000, true),
    )

    for ((previous, current, isMeloman) in testCases) {
        val price = calculatePrice(previous, current, isMeloman)
        val melomanText = if (isMeloman) "meloman" else "obychnyy"
        println("Predyd.: $previous rub, tek.: $current rub ($melomanText) -> ${"%.2f".format(price)} rub")
    }
}

fun calculatePrice(
    previousPurchases: Int,
    currentPurchase: Int,
    isMeloman: Boolean
): Double {
    var price = currentPurchase.toDouble()

    val discount = when {
        previousPurchases <= 1000 -> 0.0
        previousPurchases <= 10000 -> 100.0
        else -> price * 0.05
    }

    price -= discount

    if (isMeloman) {
        price *= 0.99
    }

    return price
}