public class HabitacionFamiliar extends Habitacion{
    private int capacidadPersonas;
    private double descuentoFamiliar;

    public HabitacionFamiliar(String nombre, int numeroNoches, String tipoHabitacion,
                              int cantidadPersonas, boolean disponible,
                              boolean roomService, boolean lavanderia,
                              boolean parqueadero, boolean clienteFrecuente,
                              int capacidadPersonas, double descuentoFamiliar) {

        super(nombre, numeroNoches, tipoHabitacion, cantidadPersonas,
                disponible, roomService, lavanderia,
                parqueadero, clienteFrecuente);

        this.capacidadPersonas = capacidadPersonas;
        this.descuentoFamiliar = descuentoFamiliar;

        setTarifaBase(60);
    }

    @Override
    public double calcularHospedaje() {
        double subtotal = getTarifaBase() * getNumeroNoches();

        double descuento = calcularDescuento(subtotal);

        // descuento extra familiar
        descuento += subtotal * (descuentoFamiliar / 100);

        double iva = calcularIVA(subtotal);

        double recargos = calcularRecargos();

        return subtotal - descuento + iva + recargos;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("===== DETALLE HABITACIÓN FAMILIAR =====");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Tipo de habitación: " + getTipoHabitacion());
        System.out.println("Número de noches: " + getNumeroNoches());
        System.out.println("Cantidad de personas: " + getCantidadPersonas());
        System.out.println("Capacidad máxima: " + capacidadPersonas);
        System.out.println("Descuento familiar: " + descuentoFamiliar + "%");
        System.out.println("Costo hospedaje: $" + calcularHospedaje());
    }


}
