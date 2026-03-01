import java.util.Scanner

fun main() {

        val scanner = Scanner(System.`in`)

        var financeiro: Double = 100.0
        val estoqueNomes = mutableListOf<String>()
        val estoquePrecos = mutableListOf<Double>()

        var continuar = true

        println("--- Bem-vindo ao Sistema de Gerenciamento ---")

        while (continuar) {
            println("\nEscolha uma opção:")
            println("1. Compra")
            println("2. Venda")
            println("3. Estoque")
            println("4. Financeiro")
            println("5. Sair")
            print("Opção: ")

            val opcao = scanner.nextLine()

            when (opcao) {
                "1" -> {
                    print("Digite o nome do produto: ")
                    val nome = scanner.nextLine()
                    print("Digite o preço do produto: ")
                    val precoStr = scanner.nextLine()
                    val preco = precoStr.toDoubleOrNull() ?: 0.0

                    if (financeiro >= preco) {
                        estoqueNomes.add(nome)
                        estoquePrecos.add(preco)
                        financeiro -= preco
                        println("Compra realizada com sucesso! R$ $preco descontados do financeiro.")
                    } else {
                        println("Saldo insuficiente no financeiro! Saldo atual: R$ $financeiro")
                    }
                }

                "2" -> {
                    if (estoqueNomes.isEmpty()) {
                        println("Não há produtos no estoque para vender.")
                    } else {
                        println("Produtos disponíveis:")
                        for (i in estoqueNomes.indices) {
                            println("${i + 1}. ${estoqueNomes[i]} - R$ ${estoquePrecos[i]}")
                        }
                        print("Escolha o número do produto para vender: ")
                        val indexStr = scanner.nextLine()
                        val index = (indexStr.toIntOrNull() ?: 0) - 1

                        if (index in estoqueNomes.indices) {
                            val precoOriginal = estoquePrecos[index]
                            val valorVenda = precoOriginal * 1.05

                            financeiro += valorVenda
                            println("Venda realizada! ${estoqueNomes[index]} vendido por R$ $valorVenda (5% de lucro).")

                            estoqueNomes.removeAt(index)
                            estoquePrecos.removeAt(index)
                        } else {
                            println("Opção inválida.")
                        }
                    }
                }

                "3" -> {
                    println("\n--- Relatório de Estoque ---")
                    if (estoqueNomes.isEmpty()) {
                        println("Estoque vazio.")
                    } else {
                        for (i in estoqueNomes.indices) {
                            println("- ${estoqueNomes[i]}: R$ ${estoquePrecos[i]}")
                        }
                    }
                }

                "4" -> {
                    println("\n--- Saldo Financeiro ---")
                    println("Valor em caixa: R$ %.2f".format(financeiro))
                }

                "5" -> {
                    continuar = false
                    println("Saindo do sistema...")
                }

                else -> {
                    println("Opção inválida, tente novamente.")
                }
            }
        }
    }
