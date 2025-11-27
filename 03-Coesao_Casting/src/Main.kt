
fun main() {
    //Casting
    //Casting é utilizado para converter um tipo de dado para outro, podendo ser automático ou manual

    //Casting Explícito: Quando o dev faz a conversão manualmente de um tipo de dado maior para o menor
    var x: Float = 5.55F
    var y: Int = x.toInt()

    println("Valor de Y: $y")
    println("Valor de X: $x")


    //Casting Explícito: Quando o dev faz a conversão manualmente de um tipo de dado menor para o maior

    x = 5.60F
    var z : Double = x.toDouble()

    println("Valor de Z: $z")
    println("Valor de X: $x")



    //Devido a conversão do tipo de dado maior para menor houve uma perda de dados

    //Casting Implícito: Ocorre quando o compilador detecta o numero especifico e converte para outro tipo

//    val a: Double = 5
    //neste caso no Kotlin ele aponta um erro dizendo que é necessário inserir o ponto e números decimais

//    println("Valor de X: $a")



}