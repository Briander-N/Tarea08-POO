import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del huésped: ");
        String nombre = sc.nextLine();

        System.out.print("Número de noches: ");
        int noches = sc.nextInt();

        System.out.print("Cantidad de personas: ");
        int cantidadPersonas = sc.nextInt();

        sc.nextLine(); // limpiar buffer

        System.out.print("Tipo de habitación (simple/suite/familiar): ");
        String tipo = sc.nextLine();

        Habitacion habitacion = null;

        switch (tipo.toLowerCase()) {

            case "simple":
                System.out.print("¿Room service? (true/false): ");
                boolean roomService = sc.nextBoolean();

                System.out.print("¿Lavandería? (true/false): ");
                boolean lavanderia = sc.nextBoolean();

                System.out.print("¿Parqueadero? (true/false): ");
                boolean parqueadero = sc.nextBoolean();

                System.out.print("¿Cliente frecuente? (true/false): ");
                boolean clienteFrecuente = sc.nextBoolean();

                System.out.print("¿Desayuno incluido? (true/false): ");
                boolean desayuno = sc.nextBoolean();

                System.out.print("Costo servicio básico: ");
                double costoBasico = sc.nextDouble();

                habitacion = new HabitacionSimple(
                        nombre, noches, tipo, cantidadPersonas,
                        true,
                        roomService, lavanderia, parqueadero,
                        clienteFrecuente,
                        desayuno, costoBasico
                );
                break;

            case "suite":
                System.out.print("¿Room service? (true/false): ");
                roomService = sc.nextBoolean();

                System.out.print("¿Lavandería? (true/false): ");
                lavanderia = sc.nextBoolean();

                System.out.print("¿Parqueadero? (true/false): ");
                parqueadero = sc.nextBoolean();

                System.out.print("¿Cliente frecuente? (true/false): ");
                clienteFrecuente = sc.nextBoolean();

                System.out.print("¿Jacuzzi? (true/false): ");
                boolean jacuzzi = sc.nextBoolean();

                System.out.print("Costo servicio premium: ");
                double premium = sc.nextDouble();

                habitacion = new Suite(
                        nombre, noches, tipo, cantidadPersonas,
                        true,
                        roomService, lavanderia, parqueadero,
                        clienteFrecuente,
                        jacuzzi, premium
                );
                break;

            case "familiar":
                System.out.print("¿Room service? (true/false): ");
                roomService = sc.nextBoolean();

                System.out.print("¿Lavandería? (true/false): ");
                lavanderia = sc.nextBoolean();

                System.out.print("¿Parqueadero? (true/false): ");
                parqueadero = sc.nextBoolean();

                System.out.print("¿Cliente frecuente? (true/false): ");
                clienteFrecuente = sc.nextBoolean();

                System.out.print("Capacidad máxima: ");
                int capacidad = sc.nextInt();

                System.out.print("Descuento familiar (%): ");
                double descuentoFamiliar = sc.nextDouble();

                habitacion = new HabitacionFamiliar(
                        nombre, noches, tipo, cantidadPersonas,
                        true,
                        roomService, lavanderia, parqueadero,
                        clienteFrecuente,
                        capacidad, descuentoFamiliar
                );
                break;

            default:
                System.out.println("Tipo de habitación no válido.");
                System.exit(0);
        }

        // Verificar disponibilidad
        if (habitacion.verificarDisponibilidad()) {
            System.out.println("\nReserva registrada con éxito.");
            habitacion.mostrarDetalle();
        } else {
            System.out.println("No disponible.");
        }

        sc.close();
    }
}