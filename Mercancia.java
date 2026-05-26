package dominio;

public class Mercancia extends Producto {
    private int idMercancia;
    private int cantidadVendida;
    private double montoTotal;
    private String nombreCliente;

    public Mercancia(int idProducto, String nombre, double precio, int piezasPorCarton,
            int idMercancia, String nombreCliente) {
        super(idProducto, nombre, precio, piezasPorCarton);
        this.idMercancia = idMercancia;
        this.nombreCliente = nombreCliente;
        this.cantidadVendida = 0;
        this.montoTotal = 0.0;
    }

    public boolean registrarVentaEnRuta(int cantidadAVender, Inventario inventario) {
        if (cantidadAVender > 0 && cantidadAVender <= inventario.getStockVehiculo()) {
            this.cantidadVendida = cantidadAVender;
            this.montoTotal = calcularMonto(this.cantidadVendida);
            inventario.descontarStockVehiculo(cantidadAVender);
            return true;
        }
        return false;
    }

    // =========================================================================
    // POLIMORFISMO DINÁMICO:
    // =========================================================================
    // Especialización: Aplica un recargo del 5% por costos logísticos de
    // distribución
    public double calcularMonto(int cantidad) {
        double valorBase = getPrecio() * cantidad;
        double cargoLogistica = valorBase * 0.05;
        return valorBase + cargoLogistica;
    }

    public int getIdMercancia() {
        return idMercancia;
    }

    public int getCantidadVendida() {
        return cantidadVendida;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String toString() {
        return "[OK] Registro de Mercancía #" + idMercancia + " | Cliente: " + nombreCliente +
                " | Cantidad: " + cantidadVendida + " cartones | Total con Cargo: $" + montoTotal;
    }
}