import java.util.Scanner;
public class administracion_hotelera {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] huespedes = new String[10];
        int[] habitaciones = new int[10];
        String[] tiposHabitacion = new String[10];
        String[] fechasEntrada = new String[10];
        String[] fechasSalida = new String[10];
        int[] cantidadesHuespedes = new int[10];
        double[] valoresReservas = new double[10];
        String[] estados = new String[10];
        int total = 0;
        int opcion;
        //--------------------------------------------//
        //--|menu_principal_administracion_hotelera|--//
        //--------------------------------------------//
        do {
            System.out.println("menu principal administracion hotelera");
            System.out.println("1) Registrar reserva");
            System.out.println("2) Editar reserva");
            System.out.println("3) Listar reservas");
            System.out.println("4) Buscar reserva");
            System.out.println("5) Eliminar reserva");
            System.out.println("6) Mostrar ocupacion");
            System.out.println("7) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                //-----------------------//
                //--|registrar_reserva|--//
                //-----------------------//
                case 1:
                    if (total >= huespedes.length) {
                        System.out.println("No hay espacio para registrar mas reservas.");
                        break;
                    }
                    int id = total + 1;
                    System.out.println("registro de reserva");
                    System.out.println("id de la reserva a registrar: " + id);
                    System.out.print("nombre del huesped: ");
                    huespedes[total] = entrada.nextLine();
                    System.out.print("numero de habitacion: ");
                    habitaciones[total] = entrada.nextInt();
                    entrada.nextLine();
                    System.out.print("tipo de habitacion: ");
                    tiposHabitacion[total] = entrada.nextLine();
                    System.out.print("fecha de entrada: ");
                    fechasEntrada[total] = entrada.nextLine();
                    System.out.print("fecha de salida: ");
                    fechasSalida[total] = entrada.nextLine();
                    System.out.print("numero de huespedes: ");
                    cantidadesHuespedes[total] = entrada.nextInt();
                    System.out.print("valor de la reserva: ");
                    valoresReservas[total] = entrada.nextDouble();
                    entrada.nextLine();
                    System.out.print("estado de la reserva: ");
                    estados[total] = entrada.nextLine();
                    System.out.println("Reserva registrada correctamente.");
                    total++;
                    break;
                //--------------------//
                //--|editar_reserva|--//
                //--------------------//
                case 2:
                    if (total == 0) {
                        System.out.println("No existen reservas registradas.");
                        break;
                    }
                    System.out.println("Datos de las reservas");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Huesped: " + huespedes[i] + " | Habitacion: " + habitaciones[i] + " | Tipo: " + tiposHabitacion[i] + " | Entrada: " + fechasEntrada[i] + " | Salida: " + fechasSalida[i] + " | Huespedes: " + cantidadesHuespedes[i] + " | Valor: " + valoresReservas[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID de la reserva: ");
                    int idBuscar = entrada.nextInt();
                    entrada.nextLine();
                    if (idBuscar >= 1 && idBuscar <= total) {
                        int posicion = idBuscar - 1;
                        System.out.println("Editar el dato de la reserva");
                        System.out.print("Nuevo nombre del huesped: ");
                        huespedes[posicion] = entrada.nextLine();
                        System.out.print("Nuevo numero de habitacion: ");
                        habitaciones[posicion] = entrada.nextInt();
                        entrada.nextLine();
                        System.out.print("Nuevo tipo de habitacion: ");
                        tiposHabitacion[posicion] = entrada.nextLine();
                        System.out.print("Nueva fecha de entrada: ");
                        fechasEntrada[posicion] = entrada.nextLine();
                        System.out.print("Nueva fecha de salida: ");
                        fechasSalida[posicion] = entrada.nextLine();
                        System.out.print("Nuevo numero de huespedes: ");
                        cantidadesHuespedes[posicion] = entrada.nextInt();
                        System.out.print("Nuevo valor de la reserva: ");
                        valoresReservas[posicion] = entrada.nextDouble();
                        entrada.nextLine();
                        System.out.print("Nuevo estado de la reserva: ");
                        estados[posicion] = entrada.nextLine();
                        System.out.println("Reserva actualizada correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //---------------------//
                //--|listar_reservas|--//
                //---------------------//
                case 3:
                    if (total == 0) {
                        System.out.println("No existen reservas registradas.");
                    } else {
                        System.out.println("Lista de reservas");
                        for (int i = 0; i < total; i++) {
                            System.out.println("ID: " + (i + 1) + " | Huesped: " + huespedes[i] + " | Habitacion: " + habitaciones[i] + " | Tipo: " + tiposHabitacion[i] + " | Entrada: " + fechasEntrada[i] + " | Salida: " + fechasSalida[i] + " | Huespedes: " + cantidadesHuespedes[i] + " | Valor: " + valoresReservas[i] + " | Estado: " + estados[i]);
                        }
                    }
                    break;
                //--------------------//
                //--|buscar_reserva|--//
                //--------------------//
                case 4:
                    if (total == 0) {
                        System.out.println("No existen reservas registradas.");
                        break;
                    }
                    System.out.println("busqueda de reserva");
                    System.out.print("ingresa la id para buscar reserva: ");
                    int idBusqueda = entrada.nextInt();
                    entrada.nextLine();
                    if (idBusqueda >= 1 && idBusqueda <= total) {
                        int posicion = idBusqueda - 1;
                        System.out.println("Datos de la reserva encontrada:");
                        System.out.println("ID: " + idBusqueda + " | Huesped: " + huespedes[posicion] + " | Habitacion: " + habitaciones[posicion] + " | Tipo: " + tiposHabitacion[posicion] + " | Entrada: " + fechasEntrada[posicion] + " | Salida: " + fechasSalida[posicion] + " | Huespedes: " + cantidadesHuespedes[posicion] + " | Valor: " + valoresReservas[posicion] + " | Estado: " + estados[posicion]);
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //----------------------//
                //--|eliminar_reserva|--//
                //----------------------//
                case 5:
                    if (total == 0) {
                        System.out.println("No existen reservas registradas.");
                        break;
                    }
                    System.out.println("Datos de las reservas");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Huesped: " + huespedes[i] + " | Habitacion: " + habitaciones[i] + " | Tipo: " + tiposHabitacion[i] + " | Entrada: " + fechasEntrada[i] + " | Salida: " + fechasSalida[i] + " | Huespedes: " + cantidadesHuespedes[i] + " | Valor: " + valoresReservas[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID de la reserva a eliminar: ");
                    int idEliminar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEliminar >= 1 && idEliminar <= total) {
                        int posicion = idEliminar - 1;
                        for (int i = posicion; i < total - 1; i++) {
                            huespedes[i] = huespedes[i + 1];
                            habitaciones[i] = habitaciones[i + 1];
                            tiposHabitacion[i] = tiposHabitacion[i + 1];
                            fechasEntrada[i] = fechasEntrada[i + 1];
                            fechasSalida[i] = fechasSalida[i + 1];
                            cantidadesHuespedes[i] = cantidadesHuespedes[i + 1];
                            valoresReservas[i] = valoresReservas[i + 1];
                            estados[i] = estados[i + 1];
                        }
                        total--;
                        System.out.println("Reserva eliminada correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //-----------------------//
                //--|mostrar_ocupacion|--//
                //-----------------------//
                case 6:
                    if (total == 0) {
                        System.out.println("No existen reservas registradas.");
                        break;
                    }
                    int habitacionesOcupadas = 0;
                    int huespedesRegistrados = 0;
                    double valorTotal = 0;
                    for (int i = 0; i < total; i++) {
                        habitacionesOcupadas++;
                        huespedesRegistrados += cantidadesHuespedes[i];
                        valorTotal += valoresReservas[i];
                    }
                    System.out.println("resumen de ocupacion");
                    System.out.println("Reservas registradas: " + total);
                    System.out.println("Habitaciones ocupadas: " + habitacionesOcupadas);
                    System.out.println("Huespedes registrados: " + huespedesRegistrados);
                    System.out.println("Valor total de reservas: " + valorTotal);
                    break;
                //------------------------------//
                //--|salir_del_menu_principal|--//
                //---...................--------//
                case 7:
                    System.out.println("Gracias por utilizar Administracion Hotelera.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 7);
        entrada.close();
    }
}