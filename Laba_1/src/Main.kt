//fun main() {
//    println("Hello, world!")
//
//    println("\"Hello world!\"")
//    println("Today is sunny!")
//
//    val city = "Москва"
//    var temperature = 20
//    temperature += 5
//    println("Город: $city, Температура: $temperature")
//
//    const val PI = 3.1415
//    println("Число PI: $PI")
//
//    val name = "Иван"
//    val birthYear = 2000
//    var age = 24
//    age += 10
//    println("Имя: $name, Год рождения: $birthYear, Возраст через 10 лет: $age")
//
//    val count: Int = 2
//    val bigNumber: Long = 1000000L
//    val price: Double = 19.99
//    val temperature2: Float = 36.6f
//    val isActive: Boolean = true
//    val grade: Char = 'A'
//    val text: String = "Hello Kotlin"
//    val anyValue: Any = "Any type"
//
//    println("Int: $count")
//    println("Long: $bigNumber")
//    println("Double: $price")
//    println("Float: $temperature2")
//    println("Boolean: $isActive")
//    println("Char: $grade")
//    println("String: $text")
//    println("Any: $anyValue")
//
//    val game = "Dota 2"
//    val year = 2005
//    val message = "$game - пользовательская карта для Warcraft III, разрабатываемая с $year года"
//    println(message)
//
//    val studentName = "Denis"
//    val studentAge = 18
//    println("Hello")
//    println("My name is $studentName")
//    println("My age is $studentAge")
//    val a = 10
//    val b = 15
//    val c = a + b + 8
//    val str = c.toString()
//    println(str)
//    val numList = arrayOf(1, 2, 3)
//    var x = 0
//    while (x < 3) {
//        println("Item $x is ${numList[x]}")
//        x = x + 1
//    }
//
//    val number: Double = 12.7
//    val integerNumber: Int = number.toInt()
//    println(integerNumber)
//
//    val num1: Int = 7
//    val num2: Double = 3.5
//    val sum = num1 + num2.toInt()
//    val division = num1 / num2
//    println("Сумма: $sum")
//    println("Деление: $division")
//
//    var x2: Int = 65
//    var isPunk = true
//    var message2 = "Hello"
//    var y = 15
//
//    print("Введите имя пользователя: ")
//    val userName = readln()
//    println("Ваше имя - $userName")
//
//    val unreadCount = 5
//    val readCount = 100
//    println("У вас ${unreadCount + readCount} сообщений.")
//
//    val a3 = 10
//    val b3 = 3
//    println("Сумма: ${a3 + b3}")
//    println("Разность: ${a3 - b3}")
//    println("Произведение: ${a3 * b3}")
//    println("Частное: ${a3 / b3}")
//    println("Остаток: ${a3 % b3}")
//
//    var count2: Int = 10
//    println("Начальное значение: $count2")
//    count2++
//    println("После инкремента: $count2")
//    count2--
//    println("После декремента: $count2")
//
//    val a4 = 5
//    val b4 = 2
//    println("Целая часть: ${a4 / b4}")
//    println("Остаток: ${a4 % b4}")
//
//    print("Введите общее количество секунд: ")
//    val totalSeconds = readln().toInt()
//    val hours = totalSeconds / 3600
//    val minutes = totalSeconds % 3600 / 60
//    val seconds = totalSeconds % 3600 % 60
//    println("$hours ч $minutes мин $seconds сек")
//
//    print("Введите температуру в Фаренгейтах: ")
//    val fahrenheit = readln().toDouble()
//    val celsius = (fahrenheit - 32) * 5 / 9
//    println("$fahrenheit°F = $celsius°C")
//}
//
// Задание 1: Переменные
//fun task1() {
//    val favoriteGame = "The Witcher 3"
//    val favoriteNumber = 7
//    val piValue = 3.14159
//    val favoriteLetter = 'K'
//
//    println("Любимая игра: $favoriteGame")
//    println("Любимая цифра: $favoriteNumber")
//    println("Число PI: $piValue")
//    println("Любимая буква: $favoriteLetter")
//}
//
// Задание 2: Работа с IDE
//fun task2() {
//    val correctCode = "val message = \"Hello World\""
//    println("Исправленный код: $correctCode")
//}
//
// Задание 3: Вычисление площади круга
//fun task3() {
//    val pi = 3.14
//    val radius = 5
//    val area = pi * radius * radius
//    println("Площадь круга: $area")
//
//    val correctArea = pi * radius.toDouble() * radius.toDouble()
//    println("Правильная площадь: $correctArea")
//}
//
// Задание 4: Консольный ввод/вывод
//fun task4() {
//    print("Введите ваше имя: ")
//    val userName = readln()
//    print("Введите ваш год рождения: ")
//    val birthYear = readln().toInt()
//    val currentYear = 2025
//    val userAge = currentYear - birthYear
//    println("$userName, вам $userAge лет")
//}
//
// Задание 5: Математика
//fun task5() {
//    print("Введите первое число: ")
//    val num1 = readln().toDouble()
//    print("Введите второе число: ")
//    val num2 = readln().toDouble()
//
//    println("$num1 + $num2 = ${num1 + num2}")
//    println("$num1 - $num2 = ${num1 - num2}")
//    println("$num1 * $num2 = ${num1 * num2}")
//}
//
// Задание 6: Сумма чисел
//fun task6() {
//    print("Введите трехзначное число: ")
//    val number = readln().toInt()
//    val digit1 = number / 100
//    val digit2 = (number % 100) / 10
//    val digit3 = number % 10
//    val sum = digit1 + digit2 + digit3
//    println("Сумма цифр числа $number: $digit1 + $digit2 + $digit3 = $sum")
//}
//
// Задание 7: Кастомный разделитель
//fun task7() {
//    print("Введите разделитель: ")
//    val separator = readln()
//    print("Введите первую строку: ")
//    val str1 = readln()
//    print("Введите вторую строку: ")
//    val str2 = readln()
//    print("Введите третью строку: ")
//    val str3 = readln()
//
//    println("$str1$separator$str2$separator$str3")
//}
//
// Задание 8: Три последовательных числа
//fun task8() {
//    print("Введите число: ")
//    val num = readln().toInt()
//    println(num)
//    println(num + 1)
//    println(num + 2)
//}
//
// Задание 9: Перевернутое число
//fun task9() {
//    print("Введите трехзначное число: ")
//    val number = readln().toInt()
//    val digit1 = number / 100
//    val digit2 = (number % 100) / 10
//    val digit3 = number % 10
//    val reversed = digit3 * 100 + digit2 * 10 + digit1
//    println("Перевернутое число: $reversed")
//}
//
// Задание 10: Число сотен числа
//fun task10() {
//    print("Введите натуральное число: ")
//    val number = readln().toInt()
//    val hundreds = (number / 100) % 10
//    println("Число сотен: $hundreds")
//}

