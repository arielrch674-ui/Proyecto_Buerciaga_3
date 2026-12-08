class ABB {
    var raiz: Nodo? = null

    fun estaVacio(): Boolean = raiz == null

    // --- INSERTAR ---
    // Orden alfabético ignorando mayúsculas/minúsculas.
    // Permite duplicados (los iguales se insertan a la derecha).
    fun insertar(valor: String) {
        raiz = insertarRec(raiz, valor)
    }

    private fun insertarRec(n: Nodo?, v: String): Nodo {
        if (n == null) {
            return Nodo(v)
        }
        if (v.compareTo(n.info, ignoreCase = true) < 0) {
            n.izq = insertarRec(n.izq, v)
        } else {
            n.der = insertarRec(n.der, v)
        }
        return n
    }

    // --- RECORRIDOS ---
    fun preOrder(n: Nodo? = raiz) {
        if (n != null) {
            print("[${n.info}] ")
            preOrder(n.izq)
            preOrder(n.der)
        }
    }

    fun inOrder(n: Nodo? = raiz) {
        if (n != null) {
            inOrder(n.izq)
            print("[${n.info}] ")
            inOrder(n.der)
        }
    }

    fun postOrder(n: Nodo? = raiz) {
        if (n != null) {
            postOrder(n.izq)
            postOrder(n.der)
            print("[${n.info}] ")
        }
    }

    // --- BUSCAR (Retorna el Nodo y el Nivel donde se encontró) ---
    // Nota: La raíz inicia en nivel 0.
    fun buscarConNivel(v: String): Pair<Nodo, Int>? {
        return buscarRec(raiz, v, 0)
    }

    private fun buscarRec(n: Nodo?, v: String, nivel: Int): Pair<Nodo, Int>? {
        if (n == null) return null

        val comparacion = v.compareTo(n.info, ignoreCase = true)
        return when {
            comparacion == 0 -> Pair(n, nivel)
            comparacion < 0 -> buscarRec(n.izq, v, nivel + 1)
            else -> buscarRec(n.der, v, nivel + 1)
        }
    }

    // --- BUSCAR PADRE (Por referencia exacta de memoria) ---
    private fun buscarPadre(actual: Nodo?, objetivo: Nodo): Nodo? {
        if (actual == null || actual === objetivo) return null

        if (actual.izq === objetivo || actual.der === objetivo) {
            return actual
        }

        val comp = objetivo.info.compareTo(actual.info, ignoreCase = true)
        return when {
            comp < 0 -> buscarPadre(actual.izq, objetivo)
            comp > 0 -> buscarPadre(actual.der, objetivo)
            else -> buscarPadre(actual.izq, objetivo) ?: buscarPadre(actual.der, objetivo)
        }
    }

    // --- ELIMINAR ---
    fun eliminar(v: String): Nodo? {
        val encontrado = buscarConNivel(v)?.first ?: return null
        eliminarNodo(encontrado)
        return encontrado
    }

    private fun eliminarNodo(e: Nodo) {
        // CASO 1: El nodo tiene DOS hijos
        if (e.izq != null && e.der != null) {
            var t = e.izq!!
            while (t.der != null) {
                t = t.der!!
            }
            val valorReemplazo = t.info
            eliminarNodo(t)
            e.info = valorReemplazo
            return
        }

        // Determinar el único hijo o null si es hoja
        val hijo: Nodo? = e.izq ?: e.der

        // CASO 2: El nodo es la RAÍZ (con 0 o 1 hijo)
        if (e === raiz) {
            raiz = hijo
            e.izq = null
            e.der = null
            return
        }

        // CASO 3: El nodo NO es la raíz (con 0 o 1 hijo)
        val p = buscarPadre(raiz, e)
        if (p != null) {
            if (p.izq === e) {
                p.izq = hijo
            } else {
                p.der = hijo
            }
        }
        e.izq = null
        e.der = null
    }

    // --- MODIFICAR (Reutiliza Eliminar e Insertar) ---
    fun modificar(anterior: String, nueva: String): Boolean {
        if (buscarConNivel(anterior) == null) {
            return false
        }
        eliminar(anterior)
        insertar(nueva)
        return true
    }

    // --- INICIALIZAR / BORRAR ÁRBOL (PostOrder) ---
    fun liberar() {
        liberarPostOrder(raiz)
        raiz = null
    }

    private fun liberarPostOrder(n: Nodo?) {
        if (n != null) {
            liberarPostOrder(n.izq)
            liberarPostOrder(n.der)
            n.izq = null
            n.der = null
        }
    }
}
