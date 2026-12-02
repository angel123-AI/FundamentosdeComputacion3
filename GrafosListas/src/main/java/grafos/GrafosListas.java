package grafos;

import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Collections;
import java.util.Stack;

public class GrafosListas {
    ArrayList<Nodos> nodos;

    public GrafosListas(String texto) {
        creaListaVertices(texto);
        agregaAristas(texto);
    }

    private void creaListaVertices(String texto) {
        String[] lineas = texto.split("\\R");
        nodos = new ArrayList<>();
        for (String linea : lineas) {
            String arista = linea.trim();
            if (arista.startsWith("{")) {
                arista = arista.substring(1).trim();
            }
            int etiqueta = arista.indexOf('[');
            if (etiqueta >= 0) {
                arista = arista.substring(0, etiqueta);
            }
            String[] extremos = arista.split("--", 2);
            if (extremos.length == 2) {
                agregarVertice(extremos[0].trim());
                agregarVertice(extremos[1].trim());
            }
        }
    }

    private void agregarVertice(String nombre) {
        for (Nodos nodo : nodos) {
            if (nodo.getNombre().equals(nombre)) {
                return;
            }
        }
        nodos.add(new Nodos(nombre));
    }

    public void display() {
        for (Nodos nodo : nodos) {
            nodo.display();
        }
    }

    private void agregaAristas(String texto) {
        String[] lineas = texto.split("\\R");
        for (String linea : lineas) {
            String arista = linea.trim();
            if (arista.startsWith("{")) {
                arista = arista.substring(1).trim();
            }
            int etiqueta = arista.indexOf('[');
            int peso = 0;
            if (etiqueta >= 0) {
                String pesoStr = arista.substring(etiqueta + 7, arista.indexOf(']', etiqueta));
                pesoStr = pesoStr.replace("\"", "").trim();
                try {
                    peso = Integer.parseInt(pesoStr.trim());
                } catch (NumberFormatException e) {
                    System.out.println("Error al convertir el peso a entero: " + pesoStr);
                }
                arista = arista.substring(0, etiqueta);
            }
            String[] extremos = arista.split("--", 2);
            if (extremos.length == 2) {
                Nodos nodo1 = new Nodos(extremos[0].trim());
                Nodos nodo2 = new Nodos(extremos[1].trim());
                if (nodo1 != null && nodo2 != null) {
                    agregarAdyacente(nodo1, nodo2, peso);
                    agregarAdyacente(nodo2, nodo1, peso);
                }
            }
        }
    }

    private void agregarAdyacente(Nodos nodoOrigen, Nodos nodoDestino, int peso) {
        for (Nodos n : nodos) {
            if (n.getNombre().equals(nodoOrigen.getNombre())) {
                n.agregarAdyacente(nodoDestino, peso);
                return;
            }
        }
    }

    private Nodos obtenerNodoPorNombre(String nombre) {
        for (Nodos nodo : nodos) {
            if (nodo.getNombre().equals(nombre)) {
                return nodo;
            }
        }
        return null;
    }

    private void reiniciarVisitados() {
        for (Nodos n : nodos) {
            n.setVisitado(false);
        }
    }

    // --- RECORRIDO DFS ---
    public void DFS(String verticeInicial, String verticeFinal) {
        reiniciarVisitados();
        Nodos nodoInicial = obtenerNodoPorNombre(verticeInicial);
        Nodos nodoFinal = obtenerNodoPorNombre(verticeFinal);

        if (nodoInicial == null || nodoFinal == null) {
            System.out.println("Uno o ambos vértices no existen en el grafo.");
            return;
        }
        System.out.println("Recorrido DFS desde " + verticeInicial + " hasta " + verticeFinal + ":");
        Stack<Nodos> stack = new Stack<>();
        stack.push(nodoInicial);
        while (!stack.isEmpty()) {
            Nodos nodoActual = stack.pop();
            if (!nodoActual.isVisitado()) {
                nodoActual.setVisitado(true);
                System.out.print(nodoActual.getNombre() + " ");
                if (nodoActual.getNombre().equals(nodoFinal.getNombre())) {
                    System.out.println("\nSe ha alcanzado el vértice final.");
                    return;
                }
            }
            for (Nodos vecino : nodoActual.getAdyacentes()) {
                Nodos vecinoReal = obtenerNodoPorNombre(vecino.getNombre());
                if (vecinoReal != null && !vecinoReal.isVisitado()) {
                    stack.push(vecinoReal);
                }
            }
        }
    }

    // --- RECORRIDO BFS ---
    public void BFS(String verticeInicial, String verticeFinal) {
        reiniciarVisitados();
        Nodos nodoInicial = obtenerNodoPorNombre(verticeInicial);
        Nodos nodoFinal = obtenerNodoPorNombre(verticeFinal);

        if (nodoInicial == null || nodoFinal == null) {
            System.out.println("Uno o ambos vértices no existen en el grafo.");
            return;
        }

        Queue<Nodos> cola = new LinkedList<>();
        nodoInicial.setVisitado(true);
        cola.add(nodoInicial);

        System.out.println("Recorrido BFS desde " + verticeInicial + " hasta " + verticeFinal + ":");
        while (!cola.isEmpty()) {
            Nodos actual = cola.poll();
            System.out.print(actual.getNombre() + " ");

            if (actual.getNombre().equals(nodoFinal.getNombre())) {
                System.out.println("\nSe ha alcanzado el vértice final.");
                break;
            }

            for (Nodos vecinoRef : actual.getAdyacentes()) {
                Nodos vecinoReal = obtenerNodoPorNombre(vecinoRef.getNombre());
                if (vecinoReal != null && !vecinoReal.isVisitado()) {
                    vecinoReal.setVisitado(true);
                    cola.add(vecinoReal);
                }
            }
        }
    }

    // --- CAMINO MÁS CORTO ---
    public String caminoMasCorto(String verticeInicial, String verticeFinal) {
        reiniciarVisitados();
        Nodos nodoInicial = obtenerNodoPorNombre(verticeInicial);
        Nodos nodoFinal = obtenerNodoPorNombre(verticeFinal);

        if (nodoInicial == null || nodoFinal == null) {
            return "Uno o ambos vértices no existen en el grafo.";
        }

        Map<String, String> padres = new HashMap<>();
        Queue<Nodos> cola = new LinkedList<>();

        nodoInicial.setVisitado(true);
        cola.add(nodoInicial);
        padres.put(nodoInicial.getNombre(), null);

        boolean encontrado = false;
        while (!cola.isEmpty()) {
            Nodos actual = cola.poll();

            if (actual.getNombre().equals(verticeFinal)) {
                encontrado = true;
                break;
            }

            for (Nodos vecinoRef : actual.getAdyacentes()) {
                Nodos vecinoReal = obtenerNodoPorNombre(vecinoRef.getNombre());
                if (vecinoReal != null && !vecinoReal.isVisitado()) {
                    vecinoReal.setVisitado(true);
                    padres.put(vecinoReal.getNombre(), actual.getNombre());
                    cola.add(vecinoReal);
                }
            }
        }

        if (!encontrado) {
            return "No hay un camino posible entre " + verticeInicial + " y " + verticeFinal;
        }

        List<String> listaCamino = new ArrayList<>();
        String pasoActual = verticeFinal;
        while (pasoActual != null) {
            listaCamino.add(pasoActual);
            pasoActual = padres.get(pasoActual);
        }
        Collections.reverse(listaCamino);

        return "Camino más corto de " + verticeInicial + " a " + verticeFinal + ": " + String.join(" -> ", listaCamino);
    }
}