import java.util.Date

fun main() {
    //Tipos de Variáveis
    val myNum = 10 //Int (Byte,Short, Int and Long)
    val myDoubleNum = 10.55 //Double
    val myLetter = 'D' // Char
    val myBoolean = true // Boolean
    val myText = "Hello" // String

    //Declaração de variável sem tipagem
    var name = "John"
    val birthyear = 1975

    println(name)
    println(birthyear)

    //Declaração com Tipagem
    var lastName : String = "Wick"
    val birthday: Int = 27
    val birthMonth: Int = 7

    println(lastName)
    println(birthday)

    println("Name: $name $lastName \nBirth date: $birthday/$birthMonth/$birthyear")

    // Declarando Variável sem valor e atribuindo em seguida
    var x : Int
    x=85
    //Caso a variável seja inicializada sem tipagem ela causará erro

    //Números Cientificos
    //Usando números na base 10
    val mynumber1: Float = 35E3F
    val mynumber2: Double = 12E4

    println(mynumber1)
    println(mynumber2)

    //Imprimindo valor Booleano
    println(myBoolean)
}