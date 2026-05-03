abstract class Habitacion {
    private int codigo;
    private String tipoHabitacion;
    private double tarifaBase;
    private int numeroNoches;
    private boolean disponible;

    private boolean roomService;
    private boolean lavanderia;
    private boolean parqueadero;

    private String nombre;
    private boolean clienteFrecuente;
    private int cantidadPersonas;

    // Constructor
    public Habitacion(String nombre, int numeroNoches, String tipoHabitacion,
                      int cantidadPersonas, boolean disponible,
                      boolean roomService, boolean lavanderia,
                      boolean parqueadero, boolean clienteFrecuente) {

        this.nombre = nombre;
        setNumeroNoches(numeroNoches);
        this.tipoHabitacion = tipoHabitacion;
        setCantidadPersonas(cantidadPersonas);
        this.disponible = disponible;

        this.roomService = roomService;
        this.lavanderia = lavanderia;
        this.parqueadero = parqueadero;
        this.clienteFrecuente = clienteFrecuente;
    }

    // Setters
    public void setNumeroNoches(int numeroNoches) {
        if (numeroNoches <= 0) {
            System.out.println("El número de noches no puede ser negativo o cero.");
            System.exit(0);
        }
        this.numeroNoches = numeroNoches;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        if (cantidadPersonas <= 0 || cantidadPersonas > 15) {
            System.out.println("Cantidad de personas inválida.");
            System.exit(0);
        }
        this.cantidadPersonas = cantidadPersonas;
    }

    public void setTarifaBase(double tarifaBase) {
        if (tarifaBase <= 0) {
            System.out.println("La tarifa debe ser positiva.");
            System.exit(0);
        }
        this.tarifaBase = tarifaBase;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Getters
    public int getNumeroNoches() {
        return numeroNoches;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public boolean isClienteFrecuente() {
        return clienteFrecuente;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public String getTipoHabitacion() {
        return tipoHabitacion;
    }

    // Métodos abstractos
    abstract double calcularHospedaje();

    abstract void mostrarDetalle();

    // Verificar disponibilidad
    public boolean verificarDisponibilidad() {
        if (!disponible) {
            System.out.println("Habitación ocupada.");
            return false;
        }
        return true;
    }

    // Calcular recargos
    public double calcularRecargos() {
        double recargos = 0;

        if (roomService) {
            recargos += 10;
        }

        if (lavanderia) {
            recargos += 8;
        }

        if (parqueadero) {
            recargos += 5;
        }

        return recargos;
    }

    // Calcular descuento
    public double calcularDescuento(double subtotal) {
        double descuento = 0;

        if (numeroNoches > 5) {
            descuento += subtotal * 0.10;
        }

        if (clienteFrecuente) {
            descuento += subtotal * 0.05;
        }

        return descuento;
    }

    // Calcular IVA
    public double calcularIVA(double subtotal) {
        return subtotal * 0.15;
    }
}