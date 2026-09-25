/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrayutilities_start;
import java.util.Scanner;

public class ArrayListUtilitiesTester {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayListUtilities_Start utils = new ArrayListUtilities_Start();

        System.out.println("==========================================");
        System.out.println(" ¡Bienvenido al Probador de ArrayList! ");
        System.out.println("==========================================");

        boolean running = true;

        while (running) {
            System.out.println("\n--- Menu de Opciones ---");
            System.out.println("1. Construir lista aleatoria (buildList)");
            System.out.println("2. Eliminar números pares (removeEvens)");
            System.out.println("3. Obtener suma (getSum)");
            System.out.println("4. Obtener promedio (getAverage)");
            System.out.println("5. Probar calculo de mediana (getMedian)");
            System.out.println("6. Contar valores entre un rango (valuesBetween)");
            System.out.println("7. Verificar si todos están en un rango (allNumbersBetween)");
            System.out.println("8. Mostrar pares consecutivos (displayConsecutivePairs)");
            System.out.println("9. Eliminar duplicados (removeDuplicates)");
            System.out.println("10. Probar eliminación incorrecta (removeElement_Bad)");
            System.out.println("11. Mover elemento al final (moveToEnd)");
            System.out.println("12. Mover elemento al inicio (moveToBegining)");
            System.out.println("13. Invertir lista (reverseList)");
            System.out.println("14. Imprimir estado de la lista (toString)");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");

            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Ingresa el tamaño de la lista: ");
                    int size = scanner.nextInt();
                    utils.buildList(size);
                    System.out.println("Lista actual: " + utils.toString());
                    break;

                case 2:
                    utils.removeEvens();
                    System.out.println("Lista tras eliminar pares: " + utils.toString());
                    break;

                case 3:
                    System.out.println("Suma de la lista: " + utils.getSum());
                    break;

                case 4:
                    System.out.println("Promedio de la lista: " + utils.getAverage());
                    break;

                case 5:
                    utils.getMedian();
                    break;

                case 6:
                    System.out.print("Ingresa limite inferior (low): ");
                    int low = scanner.nextInt();
                    System.out.print("Ingresa limite superior (high): ");
                    int high = scanner.nextInt();
                    int count = utils.valuesBetween(low, high);
                    System.out.println("Cantidad de valores entre " + low + " y " + high + ": " + count);
                    break;

                case 7:
                    System.out.print("Ingresa limite inferior (low): ");
                    int l = scanner.nextInt();
                    System.out.print("Ingresa limite superior (high): ");
                    int h = scanner.nextInt();
                    boolean all = utils.allNumbersBetween(l, h);
                    System.out.println("¿Todos los valores están entre " + l + " y " + h + "? " + all);
                    break;

                case 8:
                    utils.displayConsecutivePairs();
                    break;

                case 9:
                    utils.removeDuplicates();
                    System.out.println("Lista tras remover duplicados: " + utils.toString());
                    break;

                case 10:
                    System.out.print("Ingresa el valor a eliminar (Bad method): ");
                    int val = scanner.nextInt();
                    utils.removeElement_Bad(val);
                    System.out.println("Lista actual: " + utils.toString());
                    break;

                case 11:
                    System.out.print("Ingresa el índice a mover al final: ");
                    int idxEnd = scanner.nextInt();
                    utils.moveToEnd(idxEnd);
                    System.out.println("Lista actual: " + utils.toString());
                    break;

                case 12:
                    System.out.print("Ingresa el índice a mover al inicio: ");
                    int idxStart = scanner.nextInt();
                    utils.moveToBegining(idxStart);
                    System.out.println("Lista actual: " + utils.toString());
                    break;

                case 13:
                    utils.reverseList();
                    System.out.println("Lista invertida: " + utils.toString());
                    break;

                case 14:
                    System.out.println("Lista actual: " + utils.toString());
                    break;

                case 0:
                    running = false;
                    System.out.println("¡Gracias por probar ArrayListUtilities!");
                    break;

                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }
        scanner.close();
    }
}