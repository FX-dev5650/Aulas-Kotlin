fun main() {
    //Operadores

    //Podemos fazer operações de diversas formas, atraves da inicialização de variável,impressao,condição, etc.

    var x :Int = 100 +60
    var y = 65

    println("Valor de X: $x")
    println("Valor de Y+X: "+ (x+y))

    //Op. Aritméticos
    // + adição, - Subtração, * Multiplicação, / Divisão, % Modulo (Resto), ++ Incremento, -- Decremento

    x = ++x
    y= --y

    println("Incrementando X+1 = $x")
    println("Decrementando Y-1 = $y")

    x = x*y

    println("Multiplicação de X e y: $x")
    println(x/y)
    println(x%y)

    //Op. Relacionais == Igual a, > Maior que, < Menor que, <= Menor ou Igual a, >= Maior ou Igual a, != Diferente de
    println(y>x)
    println(y>=x)
    println(y==x)
    println(y!=x)
    println(y<=x)
    println(y<x)
    println()

    //Op. Lógicos  || Lógica OU (OR) , && Lógica E (AND), ! Lógica Não (NOT)

    println(true || false)
    println(true && false)
    println(!true)
    println(!false)

}