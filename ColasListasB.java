/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package colaslistasb;

import javax.swing.JOptionPane;

/**
 *
 * @author ZHARICK
 */
public class ColasListasB {

  // Clase interna Nodo
    static class Nodo {
        int dato;
        Nodo sig;
    }

    // Clase interna Cola
    static class Cola {
        Nodo frente, fin;

        // Insertar elemento (Enqueue)
        void insertar(int valor) {
            Nodo nuevo = new Nodo();
            nuevo.dato = valor;
            nuevo.sig = null;
            if (frente == null) { // si la cola está vacía
                frente = fin = nuevo;
            } else {
                fin.sig = nuevo;
                fin = nuevo;
            }
        }

        // Eliminar elemento (Dequeue)
        Integer eliminar() {
            if (frente == null) return null; // cola vacía
            int valor = frente.dato;
            frente = frente.sig;
            if (frente == null) fin = null;
            return valor;
        }

        // Mostrar contenido
        String mostrar() {
            if (frente == null) return "Cola vacía";
            StringBuilder sb = new StringBuilder();
            Nodo aux = frente;
            while (aux != null) {
                sb.append(aux.dato).append(" ");
                aux = aux.sig;
            }
            return sb.toString();
        }

        // Verificar si está vacía
        boolean estaVacia() {
            return frente == null;
        }
    }

    // Clase interna Pila (para invertir el orden)
    static class Pila {
        Nodo tope;

        void apilar(int valor) {
            Nodo nuevo = new Nodo();
            nuevo.dato = valor;
            nuevo.sig = tope;
            tope = nuevo;
        }

        Integer desapilar() {
            if (tope == null) return null;
            int valor = tope.dato;
            tope = tope.sig;
            return valor;
        }

        boolean estaVacia() {
            return tope == null;
        }
    }

    // ------------------ MÉTODO PRINCIPAL ------------------
    public static void main(String[] args) {
        Cola A = new Cola();
        Cola B = new Cola();
        Pila pilaAux = new Pila(); // usada para invertir el orden
        byte op = 0;
        int valor;

        while (op != 5) {
            try {
                op = Byte.parseByte(JOptionPane.showInputDialog("""
                        -----------------------------
                        MENÚ COLAS CON LISTAS (INVERTIR)
                        -----------------------------
                        1. Insertar en Cola A
                        2. Mover elementos de A → B (invertido)
                        3. Mostrar Cola A
                        4. Mostrar Cola B
                        5. Salir
                        -----------------------------
                        Digite una opción:
                        """));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un número válido");
                continue;
            }

            switch (op) {
                case 1 -> {
                    try {
                        valor = Integer.parseInt(JOptionPane.showInputDialog("Digite un número para Cola A:"));
                        A.insertar(valor);
                        JOptionPane.showMessageDialog(null, "Elemento insertado en Cola A");
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Entrada inválida");
                    }
                }

                case 2 -> {
                    if (A.estaVacia()) {
                        JOptionPane.showMessageDialog(null, "Cola A está vacía, nada que mover");
                    } else {
                        // Paso 1: Mover todos los elementos de A a la pila (invierte el orden)
                        while (!A.estaVacia()) {
                            pilaAux.apilar(A.eliminar());
                        }
                        // Paso 2: Mover todos los elementos de la pila a la cola B
                        while (!pilaAux.estaVacia()) {
                            B.insertar(pilaAux.desapilar());
                        }
                        JOptionPane.showMessageDialog(null, "Elementos movidos de A → B en orden invertido");
                    }
                }

                case 3 -> JOptionPane.showMessageDialog(null, "Cola A: " + A.mostrar());

                case 4 -> JOptionPane.showMessageDialog(null, "Cola B: " + B.mostrar());

                case 5 -> JOptionPane.showMessageDialog(null, "Gracias por usar el programa");

                default -> JOptionPane.showMessageDialog(null, "Opción no válida");
            }
        }
    }
}
