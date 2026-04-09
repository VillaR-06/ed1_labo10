package org.example;

import java.util.*;

class NodoTrie {
    Map<Character, NodoTrie> hijos;
    boolean esFin;
    int frecuencia;
    long tiempoInsercion;

    public NodoTrie() {
        hijos = new HashMap<>();
        esFin = false;
        frecuencia = 0;
        tiempoInsercion = System.nanoTime(); // para desempates
    }
}

class PalabraFreq {
    String palabra;
    int frecuencia;
    long tiempo;

    public PalabraFreq(String palabra, int frecuencia, long tiempo) {
        this.palabra = palabra;
        this.frecuencia = frecuencia;
        this.tiempo = tiempo;
    }
}


public class Trie {

    private NodoTrie raiz;

    public Trie() {
        raiz = new NodoTrie();
    }

    // INSERT

    public void insert(String word) {
        NodoTrie actual = raiz;

        for (char c : word.toCharArray()) {
            actual.hijos.putIfAbsent(c, new NodoTrie());
            actual = actual.hijos.get(c);
        }

        actual.esFin = true;
        actual.frecuencia++;

        if (actual.frecuencia == 1) {
            actual.tiempoInsercion = System.nanoTime();
        }
    }


    // SEARCH

    public boolean search(String word) {
        NodoTrie nodo = buscarNodo(word);
        return nodo != null && nodo.esFin;
    }


    // STARTS WITH

    public boolean startsWith(String prefix) {
        return buscarNodo(prefix) != null;
    }


    // BUSCAR NODO AUXILIAR

    private NodoTrie buscarNodo(String palabra) {
        NodoTrie actual = raiz;

        for (char c : palabra.toCharArray()) {
            if (!actual.hijos.containsKey(c)) {
                return null;
            }
            actual = actual.hijos.get(c);
        }
        return actual;
    }


    // AUTOCOMPLETE

    public List<String> autocomplete(String prefix) {
        List<String> resultado = new ArrayList<>();

        NodoTrie nodo = buscarNodo(prefix);
        if (nodo == null) return resultado;

        dfs(nodo, prefix, resultado);
        return resultado;
    }

    // DFS para obtener palabras
    private void dfs(NodoTrie nodo, String palabra, List<String> res) {
        if (nodo.esFin) {
            res.add(palabra);
        }

        for (char c : nodo.hijos.keySet()) {
            dfs(nodo.hijos.get(c), palabra + c, res);
        }
    }


    // AUTOCOMPLETE TOP K

    public List<String> autocomplete(String prefix, int k) {
        List<PalabraFreq> lista = new ArrayList<>();

        NodoTrie nodo = buscarNodo(prefix);
        if (nodo == null) return new ArrayList<>();

        recolectar(nodo, prefix, lista);

        // Ordenar:
        lista.sort((a, b) -> {
            if (b.frecuencia != a.frecuencia) {
                return b.frecuencia - a.frecuencia; // mayor frecuencia
            }
            return Long.compare(a.tiempo, b.tiempo); // más antigua primero
        });

        List<String> res = new ArrayList<>();
        for (int i = 0; i < Math.min(k, lista.size()); i++) {
            res.add(lista.get(i).palabra);
        }

        return res;
    }

    private void recolectar(NodoTrie nodo, String palabra, List<PalabraFreq> lista) {
        if (nodo.esFin) {
            lista.add(new PalabraFreq(palabra, nodo.frecuencia, nodo.tiempoInsercion));
        }

        for (char c : nodo.hijos.keySet()) {
            recolectar(nodo.hijos.get(c), palabra + c, lista);
        }
    }


    // RECORRIDOS


    // PREORDER (palabras)
    public void preorder() {
        dfs(raiz, "", new ArrayList<>());
    }

    // POSTORDER (estructura)
    public void postorder(NodoTrie nodo) {
        for (char c : nodo.hijos.keySet()) {
            postorder(nodo.hijos.get(c));
        }
        System.out.println(nodo);
    }

    // BFS
    public void bfs() {
        Queue<NodoTrie> cola = new LinkedList<>();
        cola.add(raiz);

        while (!cola.isEmpty()) {
            NodoTrie actual = cola.poll();

            for (char c : actual.hijos.keySet()) {
                cola.add(actual.hijos.get(c));
            }

            System.out.print(actual.hijos.keySet() + " ");
        }
    }
}