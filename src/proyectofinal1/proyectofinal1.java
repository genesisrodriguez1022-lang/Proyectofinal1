/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinal1;

import java.time.LocalTime;

import java.util.Scanner;

/**
 *Este es un programa que estaremos utilizando 
 * para ayudar a mantener un orden en el nuevo estacionamiento
 * de la ciudad y ayudar a mantener el orden
 * 
 * @Author Creado por Mariel Valladares y Marcelo Posadas
 * @Since 15/agos/25
 * @version 1.2
 * 
 */
public class proyectofinal1 {
    /*
    Parqueo
    Objetivo
    Crear una aplicación de gestión de vehículos que ingresan y salen, 
    calcular el costo de estacionamiento.
    Un sistema de gestión de parqueo el ingreso, la salida y disponibilidad de 
    parqueo de los vehículos, llevar el registro de los estacionamientos, 
    el precio a pagar por hora.
    Creación de ticket, crear un usuario llamado ticket donde permita la entra,
    la salida de los vehículos y espacios disponibles. 
    Generar factura por tiempo de estacionamiento del vehículo.
    */
    
    
/**
 * Aqui establecemos la tarifa en el parqueo por hora
 * de igual manera establecemos la capacidad limite
 */
        private static final double TARIFA_POR_HORA = 20.0;
        private static final int CAPACIDAD_MAXIMA = 20;

        // Arreglos para almacenar datos
        private static String[] placas = new String[CAPACIDAD_MAXIMA];
        private static int[] horasEntrada = new int[CAPACIDAD_MAXIMA];
        private static int vehiculosEstacionados = 0;

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int opcion;
            
/**
 * este es un metodo que utilizamos para que el cliente
 * ingrese al parqueo pueda tener a su disposicion un menu
 * en el cual pueda encontrar las funciones y servicios 
 * que podemos ofrecerle en el parqueo, como poder ser 
 * el ingreso del vehiculo, salida del vehiculo, mostrar la
 * disponibilidad del parqueo.
 * tambien se agrego una funcion de cerrar el menu si no se desea
 * ninguna de las opciones
 */
            do {
                mostrarMenuPrincipal();
                opcion = input.nextInt();

                switch (opcion) {
                    case 1:
                        registrarEntradaVehiculo(input);
                        break;
                    case 2:
                        registrarSalidaVehiculo(input);
                        break;
                    case 3:
                        mostrarEstadoEstacionamiento();
                        break;
                    case 4:
                        System.out.println("¡Gracias por usar el sistema!");
                        break;
                    default:
                        System.out.println("Opcion no valida.");
                }

            } while (opcion != 4);

            input.close();
        }

        // Función para mostrar el menú principal
        public static void mostrarMenuPrincipal() {
            System.out.println("\n=== SISTEMA DE ESTACIONAMIENTO ===");
            System.out.println("1. Registrar entrada");
            System.out.println("2. Registrar salida");
            System.out.println("3. Ver espacios disponibles");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
        }

        /**
         * Esta es la funcion que utilizamos para habilitar el 
         * ingreso de los vehiculos y de igual manera si esta lleno
         * informarle al cliente que el parqueo esta lleno
         * @param input  es lo que se utiliza para dar ingreso y 
         * agregarlo al sistema
         */
        
        // Función para registrar entrada de vehiculo
        public static void registrarEntradaVehiculo(Scanner input) {
            if (vehiculosEstacionados >= CAPACIDAD_MAXIMA) {
                System.out.println("Estacionamiento lleno. No hay espacios disponibles.");
                return;
            }

            System.out.print("Ingrese la placa del vehiculo: ");
            String placa = input.next();

            /**
             * esta funcion es la que utilizamos para obtener 
             * la hora actual y de esta manera a la hora de que 
             * el cliente este por salir mediante esta funcion
             * podremos obtener la hora y calcular cuantas horas estuvo
             * en el parqueo y asi poder cobrarle el tiempo correcto
             */
            
            // Obtener hora actual
            int horaActual = LocalTime.now().getHour();

            /**
             * Aqui esta la funcion que utilizamos para almacenar
             * los datos de los clientes que ingresan y cuanto
             * tiempo estuvieron utilizando el parqueo
             * asi se lleva un registro mas ordenado y nos ayuda a 
             * saber cuanto es lo que le toca pagar a cada cliente
             */
            
            // Almacenar datos
            placas[vehiculosEstacionados] = placa;
            horasEntrada[vehiculosEstacionados] = horaActual;
            vehiculosEstacionados++;

            System.out.println("Vehiculo registrado a las " + horaActual + ":00 horas.");
            System.out.println("Espacios disponibles: " + (CAPACIDAD_MAXIMA - vehiculosEstacionados));
        }

        /**
         * Esta es la funcion que utilizamos para regristar la salida 
         * del vehiculo y liberar el espacio para que a los clientes 
         * les aparezca que hay un nuevo espacio vacio
         * @param input es el que se utiliza para buscar por su placa
         * y eliminarlo para que el sistema detecte que ya salio 
         * y que dejo un espacio libre para un nuevo cliente
         * y en el caso de que la placa ingresada no este en sistema
         * da un mensaje de error e invita al cliente que ingrese de
         * nuevo la placa
         */
        
        // Función para registrar salida de vehículo
        public static void registrarSalidaVehiculo(Scanner input) {
            if (vehiculosEstacionados == 0) {
                System.out.println("No hay vehiculos estacionados.");
                return;
            }

            System.out.print("Ingrese la placa del vehiculo: ");
            String placa = input.next();

            // Buscar vehículo
            int indice = -1;
            for (int i = 0; i < vehiculosEstacionados; i++) {
                if (placas[i].equalsIgnoreCase(placa)) {
                    indice = i;
                    break;
                }
            }

            if (indice == -1) {
                System.out.println("No se encontro el vehiculo.");
                return;
            }

            /**
             * aqui se utiliza de nuevo la funcion de tiempo para 
             * poder calcular la hora de entrada y la hora actual 
             * y asi calcular el tiempo y el costo a pagar
             */
            // Obtener hora actual
            int horaSalida = LocalTime.now().getHour();
            int horaEntrada = horasEntrada[indice];

            /**
             * esta es la formula que se utiliza para sacar el
             * calculo  de el tiempo y salida
             */
            
            // Calcular tiempo y costo
            int horas = horaSalida - horaEntrada;
            if (horas < 1) {
                horas = 1; // Minimo 1 hora
            }
            double total = horas * TARIFA_POR_HORA;

            /**
             * Esta es la funcion que se utiliza para darle al cliente su 
             * recibo o factura con todos sus datos, donde se le
             * desglosa cada uno de los datos, placa de su vehiculo
             * hora de entrada y de salida, horas que estuvo en el parqueo
             * y el total a pagar
             */
            
            // Mostrar factura
            System.out.println("\n--- FACTURA ---");
            System.out.println("Placa: " + placa);
            System.out.println("Hora entrada: " + horaEntrada + ":00");
            System.out.println("Hora salida: " + horaSalida + ":00");
            System.out.println("Horas: " + horas);
            System.out.println("Total a pagar: " + total + " Lps");

            /**
             * esta es la funcion  que utlizamos cuando el cliente
             * desea proceder con el pago.
             */
            
            // Procesar pago
            procesarPago(input, total);

            /**
             * funcion con la cual se elimina el vehiculo del sistema 
             * tanto la placa para cuando ingresen esa placa no aparezca
             * mas en la base de datos y liberar el espacio en le parqueo
             */
            
            // Eliminar vehículo
            for (int i = indice; i < vehiculosEstacionados - 1; i++) {
                placas[i] = placas[i + 1];
                horasEntrada[i] = horasEntrada[i + 1];
            }

            vehiculosEstacionados--;
            System.out.println("Salida registrada. Espacios disponibles: " + (CAPACIDAD_MAXIMA - vehiculosEstacionados));
        }

        /**
         * Esta funcion es la que le permite al cliente proceder al pago
         * y que puedan seleccionar su metodo de pago de preferencia.
         * @param input es el que se utiliza para seleccionar el metodo de pago
         * @param total este es el total, aparte de dar su funcion de denominar
         * el total nos sirve para determinar si hay que darle cambio al cliente
         * mediante la formula de pago - total
         * con esta funcion tambien podemos avisarle al cliente que el pago
         * realizado due insuficiente y que haga el resto del pago.
         */
        
        // Función para procesar pago
        public static void procesarPago(Scanner input, double total) {
            System.out.println("\nMetodos de pago:");
            System.out.println("1. Efectivo");
            System.out.println("2. Tarjeta");
            System.out.println("3. Transferencia");
            System.out.print("Seleccione metodo: ");

            int metodo = input.nextInt();

            if (metodo == 1) {
                System.out.print("Ingrese cantidad recibida: ");
                double pago = input.nextDouble();

                if (pago >= total) {
                    System.out.println("Cambio: " + (pago - total) + " Lps");
                    System.out.println("Pago completado. ¡Gracias!");
                } else {
                    System.out.println("Cantidad insuficiente.");
                }
            } else if (metodo == 2) {
                System.out.print("Ingrese numero de tarjeta (16 digitos): ");
                String tarjeta = input.next();

                if (tarjeta.length() < 16) {
                    System.out.println("Numero de tarjeta invalido.");
                    return;
                }

                /** esta funcion es una funcion adicional cuando el cliente
                 * selecciona la forma de pago de la tarjeta se le solicita
                 * el codigo de seguridad, para que asi no sea ingresada la
                 * tarjeta que no sea el propio dueño o cliente titular 
                 * de la tarjeta
                 * 
                 * mediante este metodo de confirmacion podemos determinar 
                 * si la transaccion se lleva a cabo o es rechazado el pago
                 * dependiendo si el codigo coincide o no
                 */
                
                // Solicitar validación adicional
                System.out.println("\nSeleccione validacion:");
                System.out.println("1. ultimos 4 digitos");
                System.out.println("2. Codigo de seguridad (CVV)");
                int validacion = input.nextInt();

                boolean aprobado = false;

                if (validacion == 1) {
                    System.out.print("Ingrese los ultimos 4 digitos de la tarjeta: ");
                    String ultimos4 = input.next();
                    if (tarjeta.endsWith(ultimos4)) {
                        aprobado = true;
                    } else {
                        System.out.println("Los digitos no coinciden.");
                    }
                } else if (validacion == 2) {
                    System.out.print("Ingrese el codigo de seguridad (3 digitos): ");
                    String cvv = input.next();
                    if (cvv.matches("\\d{3}")) { // Valida que sean 3 digitos
                        aprobado = true;
                    } else {
                        System.out.println("Codigo de seguridad invalido.");
                    }
                } else {
                    System.out.println("Opcion de validacion no valida.");
                }

                if (aprobado) {
                    System.out.println("Procesando pago con tarjeta terminada en " + tarjeta.substring(12) + "...");
                    System.out.println("Pago aprobado. ¡Gracias!");
                } else {
                    System.out.println("No se pudo completar el pago.");
                }
                

            } else {
                System.out.println("Metodo no valido.");
            }
        }

        /**
         * funcion que se utiliza para mostrar el estado del parqueo si 
         * se encuentra lleno, vacio, cuantos espacios hay disponibles
         * informacion como la capacidad maxima, vehiculos estacionados,
         * espacios disponibles y mas.
         */
        
        // Función para mostrar estado del estacionamiento
        public static void mostrarEstadoEstacionamiento() {
            System.out.println("\n--- ESTADO DEL ESTACIONAMIENTO ---");
            System.out.println("Espacios totales: " + CAPACIDAD_MAXIMA);
            System.out.println("Vehículos estacionados: " + vehiculosEstacionados);
            System.out.println("Espacios disponibles: " + (CAPACIDAD_MAXIMA - vehiculosEstacionados));

            if (vehiculosEstacionados > 0) {
                System.out.println("\nVehiculos actuales:");
                for (int i = 0; i < vehiculosEstacionados; i++) {
                    System.out.println((i + 1) + ". Placa: " + placas[i] + " - Hora entrada: " + horasEntrada[i] + ":00");
                }
            }
        }//fin main
}//fin class

