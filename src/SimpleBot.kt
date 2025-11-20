/**
 * Simple grocery store bot.
 *
 * This program:
 *
 * prints the price list
 *
 * calculates income
 *
 * calculates expenses
 *
 * prints the final profit
 *
 * Author: Xaruk1
 *
 * Date: 2025-11-21
 */

fun main() {
    startingPrices()
    val income = income()
    val expenses = expenses(income)
}

//Starting prices at the beginning of the month
fun startingPrices() {
    println("Prices:")

    val bubblegumPrice = 2
    println("Bubblegum: $$bubblegumPrice")
    val toffeePrice = 0.2
    println("Toffee: $$toffeePrice")
    val iceCreamPrice = 5
    println("Ice cream: $$iceCreamPrice")
    val milkChocolatePrice = 4
    println("Milk chocolate: $$milkChocolatePrice")
    val doughnutPrices = 2.5
    println("Doughnut: $$doughnutPrices")
    val pancakePrices = 3.2
    println("Pancake: $$pancakePrices")
    println()
}

//Income at the end of the month
fun income(): Int{
    println("Earned amount:")

    val bubblegumRevenue = 202
    println("Bubblegum: $$bubblegumRevenue")
    val toffeeRevenue = 118
    println("Toffee: $$toffeeRevenue")
    val iceCreamRevenue = 2250
    println("Ice cream: $$iceCreamRevenue")
    val milkChocolateRevenue = 1680
    println("Milk chocolate: $$milkChocolateRevenue")
    val doughnutRevenue = 1075
    println("Doughnut: $$doughnutRevenue")
    val pancakeRevenue = 80
    println("Pancake: $$pancakeRevenue")

    val income =
        bubblegumRevenue + toffeeRevenue + iceCreamRevenue + milkChocolateRevenue + doughnutRevenue + pancakeRevenue

    println("Income: $$income")
    println()
    return income
}

//Total expenses during the month
fun expenses(income: Int): Int {
    println("Staff expenses:")
    val staffExpenses = readln().toInt()
    println("Other expenses:")
    val otherExpenses = readln().toInt()
    val totalExpenses = income - (staffExpenses + otherExpenses)
    println("Net income: $$totalExpenses")
    return totalExpenses
}


