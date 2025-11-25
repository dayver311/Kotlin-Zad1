import kotlin.math.min

fun main() {
    println("Какое задание запустить? \n 1, 2, 3?")
    val a = readln()
    if (a=="1") Zad1()
    else if(a=="2") Zad2()
    else if(a=="3") Zad3()
}
//Задание1
fun Zad1(){
        //Пользователь вводит сумму перевода в рублях
        println("Введите сумму преревода в рублях: ")
        val amount :Double= readLine()!!.toDouble()

        if (amount >= 35){
            val procent = 0.0075 // Процент комиссии
            //Выполняем расчёт комиссии
            val comission = (procent * amount)

            println("Сумма комиссии : %2f рублей".format(comission))
        }else{
            println("Неккоректный ввод.")
        }
    }

//Задание 2
fun Zad2() {
    println("Напишите кол-во лайков: ")
    val likes: Int = readln().toInt()
    var Stroka:String = ""
    if(likes == 1 || likes % 10 == 1 && likes !=11) Stroka = "Человеку"
    else if(likes ==11||likes % 10==2 || likes % 10==3 ||likes % 10==4) Stroka="Людям"
    else Stroka = "Людям"
    val Stroka2 = "Понравилась $likes $Stroka"
    println(Stroka2)
}

//Задание 3
fun Zad3(){
    println("Вы постоянный клиент сервиса? \n 1)ДА \n 2)Нет")
    val otvet = readln()
    var user : Boolean = false
    var itog :Double = 0.0
    if (otvet == "1") user = true
    println("Введите сумму покупки: ")
    val otvet2: Double = readln().toDouble()
    if (otvet2 > 1000 && otvet2 < 10000){
        itog = otvet2 - 100
    }
    else if (otvet2 > 10000) itog = otvet2 - (otvet2 * 0.05)
    else itog = otvet2
    if (user) itog -= itog * 0.01
    println("Итоговая сумма: $itog")
}