package dominio;

public class Inventario {
    private int stockGlobal;
    private int stockVehiculo;
    private String categoria;

    public Inventario(String categoria) {
        this.categoria = categoria;
        this.stockGlobal = 500;
        this.stockVehiculo = 0;
    }

    public void registrarEntradaAlmacen(int cantidadCartones, int piezasPorCarton) {
        if (cantidadCartones > 0 && piezasPorCarton > 0) {
            this.stockGlobal += (cantidadCartones * piezasPorCarton);
        }
    }

    public boolean cargarVehiculo(int cantidadCartones, int piezasPorCarton) {
        int piezasATraspasar = cantidadCartones * piezasPorCarton;
        if (piezasATraspasar > 0 && piezasATraspasar <= this.stockGlobal) {
            this.stockGlobal -= piezasATraspasar;
            this.stockVehiculo += piezasATraspasar;
            return true;
        }
        return false;
    }

    public void descontarStockVehiculo(int cantidad) {
        if (cantidad > 0 && cantidad <= this.stockVehiculo) {
            this.stockVehiculo -= cantidad;
        }
    }

    public int getStockGlobal() {
        return stockGlobal;
    }

    public int getStockVehiculo() {
        return stockVehiculo;
    }

    public String getCategoria() {
        return categoria;
    }
}