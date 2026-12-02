//fun main() {
    //println("Enter length ")
   // val length = readln().toIntOrNull() ?: 0

   // println("Enter width ")
    //val width = readln().toIntOrNull() ?: 0
   // if (length < 0 || width < 0) {
       // println("Ошибка: длина и ширина не могут быть отрицательными")
       // return
   // println("p = ${(length + width) * 2}")
   //println("s = ${length * width}")

    //}
//}



fun main() {
    print("Введите баллы (0–100): ")
    val points = readlnOrNull()?.toIntOrNull()

    if (points == null) {
        println("Ошибка: введите целое число")
        return
    }

    if (points < 0 || points > 100) {
        println("Ошибка: баллы должны быть от 0 до 100")
        return
    }

    val grade = when {
        points >= 90 -> "A"
        points >= 75 -> "B"
        points >= 50 -> "C"
        points >= 30 -> "D"
        else         -> "F"
    }

    println("Оценка: $grade")
}
