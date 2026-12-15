import java.util.Scanner;

public class ejercicio {

    
    public static void main(String [] args) throws Exception {
        Scanner entrada = new Scanner(System.in);
        int opcion = 0;

        
         // Variables 
         int asientosDisponibles = 20; // a. Número de asientos en el avión
         int horaInicio = 8;   // Hora de apertura (8:00 AM)
         int horaFin = 20;     // Hora de cierre (8:00 PM)

        

         // Estructura de repetición: el menú se repite hasta que el usuario elija salir
         while (opcion != 2) {
            System.out.println("\n--- SISTEMA DE RESERVAS ---");
            System.out.println("Asientos libres: " + asientosDisponibles);
            System.out.println("1. Reservar vuelo");
            System.out.println("2. Salir");
            System.out.print("Elige una opcion: ");
            opcion = entrada.nextInt();

         // Estructura de selección para el menú
         if (opcion == 1) {
             if (asientosDisponibles <= 0) {
            System.out.println("ERROR: Ya no quedan asientos disponibles.");
            return;
        } else if (asientosDisponibles > 0 ) {
           
            // Validar horario de reserva
            System.out.print("Ingresa la hora actual (0 a 23): ");
             int hora = entrada.nextInt();
                if (hora < horaInicio || hora > horaFin) {
                 System.out.println("ERROR: Reservas solo disponibles de " + horaInicio + ":00 a " + horaFin + ":00.");
                return;
                } else {
                     // Solicitar datos del pasajero
                        entrada.nextLine(); // Limpiar el buffer
                        System.out.print("Nombre del pasajero: ");
                        String nombre = entrada.nextLine(); // Limpiar el buffer

                          
                        System.out.print("Numero Documento: ");
                        String numeroDocumento = entrada.nextLine();

                         // Determinar ruta según el tipo de boleto
                        System.out.print("Tipo de boleto (1. Nacional / 2. Internacional): ");
                        int tipoBoleto = entrada.nextInt();

                         // Validar cantidad y peso del equipaje
                         System.out.print("Cantidad de maletas (maximo 2): ");
                         int maletas = entrada.nextInt();
                         System.out.print("Peso total del equipaje en kg (maximo 23 kg): ");
                         double peso = entrada.nextDouble();

                         if (maletas > 2 || peso > 23.0) {
                            System.out.println("ERROR: Excede el limite de equipaje (Max: 2 maletas y 23 kg).");
                          
                        } else {
                             // Si pasa todas las validaciones, se confirma la reserva
                         
                           System.out.println("\n¡RESERVA EXITOSA!");
                            System.out.println("Pasajero: " + nombre + " | Numero Documento: " + numeroDocumento);
                            System.out.println("Ruta: " + tipoBoleto + " | Maletas: " + maletas + " | Peso: " + peso );


                        }

                           


                        

                }


         asientosDisponibles--; // Restamos 1 asiento


        }

         } else if (opcion !=2) {
            System.out.println("Opción No Valida");
         }
        }
        System.out.println("Programa finalizado");
        entrada.close();

        
              
    }
        

}
