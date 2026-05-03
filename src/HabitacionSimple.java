public class HabitacionSimple extends Habitacion {

    private boolean desayunoIncluido;
    private double costoServicioBasico;

    // Constructor
    public HabitacionSimple(String nombre, int numeroNoches, String tipoHabitacion,
                            int cantidadPersonas, boolean disponible,
                            boolean roomService, boolean lavanderia,
                            boolean parqueadero, boolean clienteFrecuente,
                            boolean desayunoIncluido, double costoServicioBasico) {

        super(nombre, numeroNoches, tipoHabitacion, cantidadPersonas,
                disponible, roomService, lavanderia,
                parqueadero, clienteFrecuente);

        this.desayunoIncluido = desayunoIncluido;
        this.costoServicioBasico = costoServicioBasico;

        setTarifaBase(35); // tarifa fija para habitación simple
    }

    // Sobreescritura
    @Override
    public double calcularHospedaje() {
        double subtotal = getTarifaBase() * getNumeroNoches();

        double descuento = calcularDescuento(subtotal);

        double iva = calcularIVA(subtotal);

        double recargos = calcularRecargos();

        // si incluye desayuno, se suma como recargo propio
        if (desayunoIncluido) {
            recargos += costoServicioBasico;
        }

        return subtotal - descuento + iva + recargos;
    }

    // Sobreescritura
    @Override
    public void mostrarDetalle() {
        System.out.println("===== DETALLE HABITACIÓN SIMPLE =====");
        System.out.println("Nombre huésped: " + getNombre());
        System.out.println("Tipo habitación: " + getTipoHabitacion());
        System.out.println("Número de noches: " + getNumeroNoches());
        System.out.println("Cantidad personas: " + getCantidadPersonas());
        System.out.println("Desayuno incluido: " + desayunoIncluido);
        System.out.println("Costo hospedaje: $" + calcularHospedaje());
    }
}