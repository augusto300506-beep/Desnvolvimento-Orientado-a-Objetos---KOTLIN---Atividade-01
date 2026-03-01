fun main() {
    println("Digite uma operação")

    val operacao = readln().trim().replace(" ", "")

    val n1 = operacao.first().toString().toInt()
    val n2 = operacao.last().toString().toInt()

    var resultado: Any = " "

    if (operacao.contains("+")) {
        resultado = n1 + n2
    }
    if (operacao.contains("-")) {
        resultado = n1 - n2
    }
    if (operacao.contains("*")) {
        resultado = n1 * n2
    }
    if (operacao.contains("/")) {
        resultado = n1.toDouble() / n2.toDouble()
    }

    println("resultado: $resultado")
}