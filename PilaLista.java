
package pilalista;

import javax.swing.JOptionPane;

/**
 *
 * @author ZHARICK
 */
public class PilaLista {

    /**
     * @param args the command line arguments
     */
    static class Nodo {
        int dato;
        Nodo sig;
    }
    public static void main(String[] args) {
        Nodo tope = null;
        byte op = 0;
        int valor;

        while (op !=4){
         try {
                op = Byte.parseByte(JOptionPane.showInputDialog("""
                        ------------------------------
                        MENÚ PILA CON LISTAS
                        ------------------------------
                        1. Insertar (Push)
                        2. Eliminar (Pop)
                        3. Mostrar
                        4. Salir
                        ------------------------------
                        Digite una opción:
                        """));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un número válido");
                continue;
            }

            switch (op) {
                case 1 -> {
                 
                    try {
                        valor = Integer.parseInt(JOptionPane.showInputDialog("Digite el valor a insertar:"));
                        Nodo nuevo = new Nodo();
                        nuevo.dato = valor;
                        nuevo.sig = tope; // el nuevo apunta al anterior tope
                        tope = nuevo; // el nuevo se convierte en el nuevo tope
                        JOptionPane.showMessageDialog(null, "Elemento insertado correctamente");
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Valor inválido");
                    }
                }

                case 2 -> {
                   
                    if (tope == null) {
                        JOptionPane.showMessageDialog(null, "Underflow - La pila está vacía");
                    } else {
                        int eliminado = tope.dato;
                        tope = tope.sig; // se elimina el nodo superior
                        JOptionPane.showMessageDialog(null, "Elemento eliminado: " + eliminado);
                    }
                }

                case 3 -> {
                
                    if (tope == null) {
                        JOptionPane.showMessageDialog(null, "Pila vacía");
                    } else {
                        StringBuilder pilaStr = new StringBuilder("Contenido de la pila:\n");
                        Nodo aux = tope;
                        while (aux != null) {
                            pilaStr.append(aux.dato).append("\n");
                            aux = aux.sig;
                        }
                        JOptionPane.showMessageDialog(null, pilaStr.toString());
                    }
                }

                case 4 -> JOptionPane.showMessageDialog(null, "Gracias por usar el programa");

                default -> JOptionPane.showMessageDialog(null, "Opción no válida");
            }
        }
    }
}
