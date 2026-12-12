// Arbol binario de busqueda: ingreso de una serie de elementos y recorridos
// inorden, preorden y posorden (ademas de buscar y eliminar)
// Autor: Michael Alexander Daza Vargas
//
// Representacion: tres listas paralelas; la posicion i de las tres describe un mismo nodo
//  - datos:     valor guardado en el nodo i
//  - izquierdo: posicion del hijo izquierdo del nodo i (-1 si no tiene)
//  - derecho:   posicion del hijo derecho del nodo i (-1 si no tiene)
// La variable raiz guarda la posicion de la raiz (-1 si el arbol esta vacio).
//
// Regla del arbol de busqueda: a la izquierda van los menores, a la derecha los mayores,
// y no se aceptan valores repetidos.
//
// Los recorridos se hacen sin recursion: una pila (ArrayDeque) cumple el papel
// de la pila de llamadas que usaria un metodo recursivo.

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class ArbolBinario {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        List<Integer> datos = new ArrayList<>();
        List<Integer> izquierdo = new ArrayList<>();
        List<Integer> derecho = new ArrayList<>();

        int raiz = -1;
        int totalNodos = 0;
        boolean sistemaActivo = true;

        while (sistemaActivo) {
            System.out.println("\n========== ARBOL BINARIO DE BUSQUEDA ==========");
            System.out.println("1. Ingresar una serie de elementos");
            System.out.println("2. Recorrido inorden");
            System.out.println("3. Recorrido preorden");
            System.out.println("4. Recorrido posorden");
            System.out.println("5. Buscar un elemento");
            System.out.println("6. Eliminar un elemento");
            System.out.println("7. Mostrar el arbol");
            System.out.println("8. Salir");
            System.out.println("Seleccione una opcion: ");

            int opcion;
            try {
                opcion = Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite un numero entre 1 y 8");
                continue;
            }

            if (opcion < 1 || opcion > 8) {
                System.out.println("La opcion debe estar entre 1 y 8");
                continue;
            }

            switch (opcion) {
                case 1: // Insertar una serie de elementos
                    System.out.println("\n===== Ingresar una serie de elementos =====");
                    System.out.println("Escriba enteros separados por espacios o comas (ejemplo: 60 40 90 30 50): ");
                    String linea = entrada.nextLine().trim();
                    if (linea.isEmpty()) {
                        System.out.println("No escribio ningun elemento");
                        break;
                    }

                    String[] partes = linea.split("[,\\s]+");
                    for (String parte : partes) {
                        int valorIns;
                        try {
                            valorIns = Integer.parseInt(parte);
                        } catch (NumberFormatException e) {
                            System.out.println("\"" + parte + "\" no es un entero y se omite");
                            continue;
                        }

                        // Arbol vacio: el nuevo nodo es la raiz
                        if (raiz == -1) {
                            datos.add(valorIns);
                            izquierdo.add(-1);
                            derecho.add(-1);
                            raiz = datos.size() - 1;
                            totalNodos++;
                            System.out.println(valorIns + " queda como raiz");
                            continue;
                        }

                        // Se baja desde la raiz: menores a la izquierda, mayores a la derecha
                        int actualIns = raiz;
                        while (true) {
                            int datoIns = datos.get(actualIns);
                            if (valorIns == datoIns) {
                                System.out.println(valorIns + " ya existe y se descarta");
                                break;
                            }
                            if (valorIns < datoIns) {
                                if (izquierdo.get(actualIns) == -1) {
                                    datos.add(valorIns);
                                    izquierdo.add(-1);
                                    derecho.add(-1);
                                    izquierdo.set(actualIns, datos.size() - 1);
                                    totalNodos++;
                                    System.out.println(valorIns + " queda a la izquierda de " + datoIns);
                                    break;
                                }
                                actualIns = izquierdo.get(actualIns);
                            } else {
                                if (derecho.get(actualIns) == -1) {
                                    datos.add(valorIns);
                                    izquierdo.add(-1);
                                    derecho.add(-1);
                                    derecho.set(actualIns, datos.size() - 1);
                                    totalNodos++;
                                    System.out.println(valorIns + " queda a la derecha de " + datoIns);
                                    break;
                                }
                                actualIns = derecho.get(actualIns);
                            }
                        }
                    }
                    break;

                case 2: // Inorden: izquierdo, raiz, derecho (sale ordenado de menor a mayor)
                    if (raiz == -1) {
                        System.out.println("El arbol esta vacio");
                        break;
                    }
                    Deque<Integer> pilaIn = new ArrayDeque<>();
                    String salidaIn = "";
                    int actualIn = raiz;
                    while (actualIn != -1 || !pilaIn.isEmpty()) {
                        // Se baja por la izquierda guardando el camino en la pila
                        while (actualIn != -1) {
                            pilaIn.push(actualIn);
                            actualIn = izquierdo.get(actualIn);
                        }
                        // Se saca el ultimo nodo guardado, se visita y se sigue por su derecha
                        actualIn = pilaIn.pop();
                        salidaIn += datos.get(actualIn) + " ";
                        actualIn = derecho.get(actualIn);
                    }
                    System.out.println("Inorden (izquierdo, raiz, derecho): " + salidaIn.trim());
                    break;

                case 3: // Preorden: raiz, izquierdo, derecho
                    if (raiz == -1) {
                        System.out.println("El arbol esta vacio");
                        break;
                    }
                    Deque<Integer> pilaPre = new ArrayDeque<>();
                    String salidaPre = "";
                    pilaPre.push(raiz);
                    while (!pilaPre.isEmpty()) {
                        int nodoPre = pilaPre.pop();
                        salidaPre += datos.get(nodoPre) + " ";
                        // Se apila primero el derecho para que el izquierdo salga antes
                        if (derecho.get(nodoPre) != -1) {
                            pilaPre.push(derecho.get(nodoPre));
                        }
                        if (izquierdo.get(nodoPre) != -1) {
                            pilaPre.push(izquierdo.get(nodoPre));
                        }
                    }
                    System.out.println("Preorden (raiz, izquierdo, derecho): " + salidaPre.trim());
                    break;

                case 4: // Posorden: izquierdo, derecho, raiz (con dos pilas)
                    if (raiz == -1) {
                        System.out.println("El arbol esta vacio");
                        break;
                    }
                    Deque<Integer> pilaPos1 = new ArrayDeque<>();
                    Deque<Integer> pilaPos2 = new ArrayDeque<>();
                    String salidaPos = "";
                    pilaPos1.push(raiz);
                    while (!pilaPos1.isEmpty()) {
                        int nodoPos = pilaPos1.pop();
                        pilaPos2.push(nodoPos);
                        if (izquierdo.get(nodoPos) != -1) {
                            pilaPos1.push(izquierdo.get(nodoPos));
                        }
                        if (derecho.get(nodoPos) != -1) {
                            pilaPos1.push(derecho.get(nodoPos));
                        }
                    }
                    // La segunda pila entrega los nodos en el orden inverso al de llegada
                    while (!pilaPos2.isEmpty()) {
                        salidaPos += datos.get(pilaPos2.pop()) + " ";
                    }
                    System.out.println("Posorden (izquierdo, derecho, raiz): " + salidaPos.trim());
                    break;

                case 5: // Buscar: en cada nodo se descarta uno de los dos subarboles
                    if (raiz == -1) {
                        System.out.println("El arbol esta vacio");
                        break;
                    }
                    System.out.println("Escriba el valor a buscar: ");
                    int valorBus;
                    try {
                        valorBus = Integer.parseInt(entrada.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Debe escribir un numero entero");
                        break;
                    }
                    int actualBus = raiz;
                    int comparaciones = 0;
                    boolean encontrado = false;
                    String camino = "";
                    while (actualBus != -1) {
                        int datoBus = datos.get(actualBus);
                        comparaciones++;
                        if (!camino.isEmpty()) {
                            camino += " -> ";
                        }
                        camino += datoBus;
                        if (valorBus == datoBus) {
                            encontrado = true;
                            break;
                        }
                        if (valorBus < datoBus) {
                            actualBus = izquierdo.get(actualBus);
                        } else {
                            actualBus = derecho.get(actualBus);
                        }
                    }
                    if (encontrado) {
                        System.out.println(valorBus + " esta en el arbol");
                    } else {
                        System.out.println(valorBus + " no esta en el arbol");
                    }
                    System.out.println("Camino: " + camino + " (" + comparaciones + " comparaciones, "
                            + totalNodos + " nodos en total)");
                    break;

                case 6: // Eliminar: hoja, un hijo o dos hijos
                    if (raiz == -1) {
                        System.out.println("El arbol esta vacio");
                        break;
                    }
                    System.out.println("Escriba el valor a eliminar: ");
                    int valorEli;
                    try {
                        valorEli = Integer.parseInt(entrada.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Debe escribir un numero entero");
                        break;
                    }

                    // Se busca el nodo y tambien su padre
                    int actualEli = raiz;
                    int padreEli = -1;
                    boolean esIzquierdoEli = false;
                    while (actualEli != -1 && datos.get(actualEli) != valorEli) {
                        padreEli = actualEli;
                        if (valorEli < datos.get(actualEli)) {
                            esIzquierdoEli = true;
                            actualEli = izquierdo.get(actualEli);
                        } else {
                            esIzquierdoEli = false;
                            actualEli = derecho.get(actualEli);
                        }
                    }
                    if (actualEli == -1) {
                        System.out.println(valorEli + " no esta en el arbol. No se elimino nada");
                        break;
                    }

                    if (izquierdo.get(actualEli) != -1 && derecho.get(actualEli) != -1) {
                        // Dos hijos: se reemplaza por el menor del subarbol derecho
                        int padreSuc = actualEli;
                        int suc = derecho.get(actualEli);
                        while (izquierdo.get(suc) != -1) {
                            padreSuc = suc;
                            suc = izquierdo.get(suc);
                        }
                        System.out.println(valorEli + " tiene dos hijos: lo reemplaza " + datos.get(suc)
                                + ", el menor de su subarbol derecho");
                        datos.set(actualEli, datos.get(suc));
                        if (padreSuc == actualEli) {
                            derecho.set(padreSuc, derecho.get(suc));
                        } else {
                            izquierdo.set(padreSuc, derecho.get(suc));
                        }
                        datos.set(suc, null);
                        izquierdo.set(suc, -1);
                        derecho.set(suc, -1);
                    } else {
                        // Hoja o un solo hijo: el padre se enlaza directamente con el hijo (o con nada)
                        int hijoEli;
                        if (izquierdo.get(actualEli) != -1) {
                            hijoEli = izquierdo.get(actualEli);
                            System.out.println(valorEli + " tiene solo hijo izquierdo: ese hijo ocupa su lugar");
                        } else if (derecho.get(actualEli) != -1) {
                            hijoEli = derecho.get(actualEli);
                            System.out.println(valorEli + " tiene solo hijo derecho: ese hijo ocupa su lugar");
                        } else {
                            hijoEli = -1;
                            System.out.println(valorEli + " es una hoja: se quita sin mas cambios");
                        }
                        if (padreEli == -1) {
                            raiz = hijoEli;
                        } else if (esIzquierdoEli) {
                            izquierdo.set(padreEli, hijoEli);
                        } else {
                            derecho.set(padreEli, hijoEli);
                        }
                        datos.set(actualEli, null);
                        izquierdo.set(actualEli, -1);
                        derecho.set(actualEli, -1);
                    }
                    totalNodos--;
                    System.out.println(valorEli + " eliminado");

                    // Si no queda ningun nodo, se reinician las tres listas
                    if (totalNodos == 0) {
                        datos.clear();
                        izquierdo.clear();
                        derecho.clear();
                        raiz = -1;
                    }
                    break;

                case 7: // Mostrar el arbol de lado y las tres listas paralelas
                    if (raiz == -1) {
                        System.out.println("El arbol esta vacio");
                        break;
                    }
                    System.out.println("\nArbol de lado (raiz a la izquierda; arriba los mayores, abajo los menores):");
                    // Recorrido inorden invertido (derecho, raiz, izquierdo) con la profundidad de cada nodo
                    Deque<Integer> pilaNodos = new ArrayDeque<>();
                    Deque<Integer> pilaNiveles = new ArrayDeque<>();
                    int actualMos = raiz;
                    int nivelMos = 0;
                    while (actualMos != -1 || !pilaNodos.isEmpty()) {
                        while (actualMos != -1) {
                            pilaNodos.push(actualMos);
                            pilaNiveles.push(nivelMos);
                            actualMos = derecho.get(actualMos);
                            nivelMos++;
                        }
                        actualMos = pilaNodos.pop();
                        nivelMos = pilaNiveles.pop();
                        System.out.println("    ".repeat(nivelMos) + datos.get(actualMos));
                        actualMos = izquierdo.get(actualMos);
                        nivelMos++;
                    }

                    System.out.println("\nListas paralelas (la raiz esta en la posicion " + raiz + "):");
                    System.out.println("pos | dato  | izq | der");
                    for (int i = 0; i < datos.size(); i++) {
                        String datoTexto = datos.get(i) == null ? "libre" : String.valueOf(datos.get(i));
                        String izqTexto = izquierdo.get(i) == -1 ? "-" : String.valueOf(izquierdo.get(i));
                        String derTexto = derecho.get(i) == -1 ? "-" : String.valueOf(derecho.get(i));
                        System.out.printf("%3d | %-5s | %-3s | %-3s%n", i, datoTexto, izqTexto, derTexto);
                    }
                    System.out.println("Nodos en el arbol: " + totalNodos);
                    break;

                case 8: // Salir
                    sistemaActivo = false;
                    System.out.println("Fin del programa");
                    break;
            }
        }
        entrada.close();
    }
}
