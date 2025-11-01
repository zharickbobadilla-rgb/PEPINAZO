
package colaslistasa;

import javax.swing.JOptionPane;

/**
 *
 * @author ZHARICK
 */
public class ColasListasA {

    static class Nodo {
        int dato;
        Nodo sig;
    }


    static class Cola {
        Nodo frente, fin;

        
        void insertar(int valor) {
            Nodo nuevo = new Nodo();
            nuevo.dato = valor;
            nuevo.sig = null;
            if (frente == null) {
                frente = nuevo;
                fin = nuevo;
            } else {
                fin.sig = nuevo;
                fin = nuevo;
            }
        }


        Integer eliminar() {
            if (frente == null) {
                return null; 
            }
            int valor = frente.dato;
            frente = frente.sig;
            if (frente == null) fin = null;
            return valor;
        }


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


        boolean estaVacia() {
            return frente == null;
        }
    }


    public static void main(String[] args) {
        Cola A = new Cola();
        Cola B = new Cola();
        byte op = 0;
        int valor;

        while (op != 5) {
            try {
                op = Byte.parseByte(JOptionPane.showInputDialog("""
                        -----------------------------
                        MENÚ COLAS CON LISTAS
                        -----------------------------
                        1. Insertar en Cola A
                        2. Mover elementos de A → B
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
                        while (!A.estaVacia()) {
                            int temp = A.eliminar(); 
                            B.insertar(temp);       
                        }
                        JOptionPane.showMessageDialog(null, "Elementos movidos de A → B");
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