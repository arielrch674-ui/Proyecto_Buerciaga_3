import java.util.Scanner
fun main() {
    val scanner = Scanner(System.`in`)
    val arbol = ABB()
    var opcion: Int

    fun pausar() {
        println("\nPresiona ENTER para volver al menú principal...")
        scanner.nextLine()
    }
    do {
        println("\n==========================================")
        println("   PRÁCTICA: ÁRBOL BINARIO DE BÚSQUEDA")
        println("==========================================")
        println("1. Inicializar / Borrar Árbol")
        println("2. Mostrar Árbol")
        println("3. Buscar")
        println("4. Insertar")
        println("5. Eliminar")
        println("6. Modificar")
        println("7. Créditos")
        println("8. Salir")
        print("Selecciona una opción: ")

        val entrada = scanner.nextLine().trim()
        opcion = entrada.toIntOrNull() ?: -1

        when (opcion) {
            1 -> {
                arbol.liberar()
                println("\nEl árbol ha sido inicializado/borrado correctamente (PostOrder).")
                pausar()
            }

            2 -> {
                if (arbol.estaVacio()) {
                    println("\nADVERTENCIA: El árbol está vacío. No hay elementos para mostrar.")
                } else {
                    println("\nElige el tipo de recorrido:")
                    println("1. PreOrder")
                    println("2. InOrder")
                    println("3. PostOrder")
                    print("Opción de recorrido: ")
                    when (scanner.nextLine().trim()) {
                        "1" -> {
                            print("\nRecorrido PreOrder: ")
                            arbol.preOrder()
                            println()
                        }
                        "2" -> {
                            print("\nRecorrido InOrder: ")
                            arbol.inOrder()
                            println()
                        }
                        "3" -> {
                            print("\nRecorrido PostOrder: ")
                            arbol.postOrder()
                            println()
                        }
                        else -> println("\nOpción de recorrido no válida.")
                    }
                }
                pausar()
            }

            3 -> {
                if (arbol.estaVacio()) {
                    println("\nEl árbol está vacío.")
                } else {
                    print("\nIngresa la palabra a buscar: ")
                    val palabra = scanner.nextLine().trim()
                    val resultado = arbol.buscarConNivel(palabra)
                    if (resultado != null) {
                        val (nodoEncontrado, nivel) = resultado
                        println("Elemento encontrado: \"${nodoEncontrado.info}\" en el nivel $nivel.")
                    } else {
                        println("La palabra \"$palabra\" NO se encuentra almacenada en el árbol.")
                    }
                }
                pausar()
            }

            4 -> {
                print("\nIngresa la palabra a insertar: ")
                val palabra = scanner.nextLine().trim()
                if (palabra.isEmpty()) {
                    println("No se puede insertar una cadena vacía.")
                } else {
                    arbol.insertar(palabra)
                    println("Palabra \"$palabra\" insertada correctamente.")
                }
                pausar()
            }

            5 -> {
                if (arbol.estaVacio()) {
                    println("\nEl árbol está vacío. No hay nada que eliminar.")
                } else {
                    print("\nIngresa la palabra a eliminar: ")
                    val palabra = scanner.nextLine().trim()
                    val eliminado = arbol.eliminar(palabra)
                    if (eliminado != null) {
                        println("La palabra \"${eliminado.info}\" fue eliminada correctamente.")
                    } else {
                        println("No se encontró la palabra \"$palabra\". No se realizó ninguna operación.")
                    }
                }
                pausar()
            }

            6 -> {
                if (arbol.estaVacio()) {
                    println("\nEl árbol está vacío. No hay elementos para modificar.")
                } else {
                    print("\nIngresa la palabra a modificar: ")
                    val vieja = scanner.nextLine().trim()
                    if (arbol.buscarConNivel(vieja) == null) {
                        println("No se pudo localizar \"$vieja\". No procede la operación.")
                    } else {
                        print("Ingresa la nueva palabra: ")
                        val nueva = scanner.nextLine().trim()
                        if (nueva.isEmpty()) {
                            println("La nueva palabra no puede estar vacía.")
                        } else {
                            arbol.modificar(vieja, nueva)
                            println("Se reemplazó \"$vieja\" por \"$nueva\" manteniendo el orden del ABB.")
                        }
                    }
                }
                pausar()
            }

            7 -> {
                println("\n==========================================")
                println("                 CRÉDITOS                 ")
                println("==========================================")
                println("Materia: Estructuras de Datos")
                println("Integrantes del equipo:")
                println(" - [David Murillo Rivera] - Matrícula: [25420201]")
                println(" - [Nombre Completo 2] - Matrícula: [000000]")
                println(" - [Nombre Completo 2] - Matrícula: [000000]")
                println("==========================================")
                pausar()
            }
            8 -> {
                println("\nSaliendo del programa... ¡Hasta luego!")
            }

            else -> {
                println("\nOpción inválida. Por favor selecciona un número del 1 al 8.")
                pausar()
            }
        }
    } while (opcion != 8)
}
