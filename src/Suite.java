public class Suite extends Habitacion{

    private boolean jacuzzi;
    private double servicioPremium;

    public Suite (String nombre, int numeroNoches, String tipoHabitacion,
                            int cantidadPersonas, boolean disponible,
                            boolean roomService, boolean lavanderia,
                            boolean parqueadero, boolean clienteFrecuente, boolean jacuzzi, double servicioPremium){

        super(nombre, numeroNoches, tipoHabitacion, cantidadPersonas,
                disponible, roomService, lavanderia,
                parqueadero, clienteFrecuente);

        this.jacuzzi = jacuzzi;
        this.servicioPremium = servicioPremium;

        setTarifaBase(80); // tarifa fija para habitación simple
    }

    @Override
    public double calcularHospedaje() {
        double subtotal = getTarifaBase() * getNumeroNoches();

        double descuento = calcularDescuento(subtotal);

        double iva = calcularIVA(subtotal);

        double recargos = calcularRecargos();

        // si incluye desayuno, se suma como recargo propio
        recargos += servicioPremium;
        if (jacuzzi) {
            recargos += 20;
        }

        return subtotal - descuento + iva + recargos;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("===== DETALLE SUITE =====");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Tipo de habitación: " + getTipoHabitacion());
        System.out.println("Número de noches: " + getNumeroNoches());
        System.out.println("Cantidad de personas: " + getCantidadPersonas());
        System.out.println("Jacuzzi: " + jacuzzi);
        System.out.println("Servicio premium: $" + servicioPremium);
        System.out.println("Costo hospedaje: $" + calcularHospedaje());
    }

}
