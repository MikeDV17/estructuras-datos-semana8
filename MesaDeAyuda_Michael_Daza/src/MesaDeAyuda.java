// Mesa de ayuda de un laboratorio: cola, lista y pila en Java
// Autor: Michael Alexander Daza Vargas
//
// Estructuras:
//  - Cola  (colaPendientes): solicitudes nuevas; entran por el final y se atienden por el frente (FIFO)
//  - Lista (listaAtendidos): historial de casos atendidos, que se consulta por posicion
//  - Pila  (pilaAtenciones): atenciones en orden inverso; la cima es la mas reciente (LIFO) y permite deshacer

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class MesaDeAyuda {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        Deque<String> colaPendientes = new ArrayDeque<>();
        List<String> listaAtendidos = new ArrayList<>();
        Deque<String> pilaAtenciones = new ArrayDeque<>();

        int siguienteNumero = 1;
        boolean sistemaActivo = true;

        while (sistemaActivo) {
            System.out.println("\n========== MESA DE AYUDA LABORATORIO ==========");
            System.out.println("1. Registrar una solicitud");
            System.out.println("2. Atender la siguiente solicitud");
            System.out.println("3. Ver la cola de espera");
            System.out.println("4. Consultar el historial de atenciones");
            System.out.println("5. Deshacer la ultima atencion");
            System.out.println("6. Salir");
            System.out.println("Seleccione una opcion: ");

            // La opcion se lee como texto y se convierte; si no es un entero, se vuelve al menu
            int opcion;
            try {
                opcion = Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite un numero entre 1 y 6");
                continue;
            }

            if (opcion < 1 || opcion > 6) {
                System.out.println("La opcion debe estar entre 1 y 6");
                continue;
            }

            switch (opcion) {
                case 1: // Registrar una solicitud: al final de la cola
                    System.out.println("\n======== Registrar una solicitud ========");
                    String nombreSolicitante;
                    String descripcion;

                    // Nombre: no vacio y solo letras (con tildes y enie), separadas por espacio, guion o apostrofe
                    while (true) {
                        System.out.println("Digite el nombre de quien hace la solicitud: ");
                        nombreSolicitante = entrada.nextLine().trim();
                        if (nombreSolicitante.isEmpty()) {
                            System.out.println("Ingrese el nombre del solicitante");
                            continue;
                        }
                        if (!nombreSolicitante.matches("\\p{L}+(?:[ '-]+\\p{L}+)*")) {
                            System.out.println("Escriba el nombre sin numeros; puede usar espacios, guiones y apostrofes");
                            continue;
                        }
                        break;
                    }

                    // Descripcion: entre 5 y 120 caracteres y con al menos una letra
                    while (true) {
                        System.out.println("Describa la falta entre 5 y 120 caracteres");
                        descripcion = entrada.nextLine().trim();
                        if (descripcion.length() < 5 || descripcion.length() > 120) {
                            System.out.println("La descripcion debe tener entre 5 y 120 caracteres");
                            continue;
                        }
                        boolean contieneLetra = false;
                        for (int i = 0; i < descripcion.length(); i++) {
                            if (Character.isLetter(descripcion.charAt(i))) {
                                contieneLetra = true;
                                break;
                            }
                        }
                        if (!contieneLetra) {
                            System.out.println("La descripcion debe incluir al menos una letra");
                            continue;
                        }
                        break;
                    }

                    String solicitud = "caso: " + siguienteNumero
                            + " | Solicitante: " + nombreSolicitante
                            + " | Falla: " + descripcion;
                    colaPendientes.addLast(solicitud);
                    siguienteNumero++;
                    System.out.println("Solicitud registrada -> " + solicitud);
                    break;

                case 2: // Atender: sale del frente de la cola, pasa al historial y a la cima de la pila
                    if (colaPendientes.isEmpty()) {
                        System.out.println("No hay solicitudes pendientes");
                        break;
                    }
                    String solicitudAtendida = colaPendientes.removeFirst();
                    listaAtendidos.add(solicitudAtendida);
                    pilaAtenciones.push(solicitudAtendida);
                    System.out.println("Solicitud atendida: " + solicitudAtendida);
                    break;

                case 3: // Ver la cola sin sacar nada
                    if (colaPendientes.isEmpty()) {
                        System.out.println("La cola de espera esta vacia");
                        break;
                    }
                    int turno = 1;
                    System.out.println("\nSolicitudes en espera: ");
                    for (String solicitudEnEspera : colaPendientes) {
                        System.out.println("Turno No." + turno + ": " + solicitudEnEspera);
                        turno++;
                    }
                    break;

                case 4: // Historial: la lista se recorre por posicion
                    if (listaAtendidos.isEmpty()) {
                        System.out.println("Todavia no hay atenciones registradas");
                        break;
                    }
                    System.out.println("\n===== Historial de atenciones =====");
                    for (int i = 0; i < listaAtendidos.size(); i++) {
                        System.out.println((i + 1) + ". " + listaAtendidos.get(i));
                    }
                    break;

                case 5: // Deshacer: la cima de la pila vuelve al frente de la cola
                    if (pilaAtenciones.isEmpty()) {
                        System.out.println("No hay atenciones para deshacer");
                        break;
                    }
                    String casoReabierto = pilaAtenciones.pop();
                    listaAtendidos.remove(listaAtendidos.size() - 1);
                    colaPendientes.addFirst(casoReabierto);
                    System.out.println("Caso reabierto: " + casoReabierto);
                    System.out.println("Quedo primero en la cola de espera");
                    break;

                case 6: // Salir
                    sistemaActivo = false;
                    System.out.println("Hasta la vista <Mesa de ayuda cerrada>");
                    break;
            }
        }
        entrada.close();
    }
}
