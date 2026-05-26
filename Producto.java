package dominio;

public class Producto {
    private int idProducto;
    private String nombre;
    private double precio;
    private int piezasPorCarton;

    public Producto(int idProducto, String nombre, double precio, int piezasPorCarton) {
        setIdProducto(idProducto);
        setNombre(nombre);
        setPrecio(precio);
        setPiezasPorCarton(piezasPorCarton);
    }

    // VERSIÓN 1: Recibe un único argumento de tipo double (porcentaje de aumento)
    // Se usa cuando el dueño del negocio necesita hacer un aumento
    // de precios general por inflación o ajuste de temporada
    // a todos los productos basándose en un porcentaje.
    public void actualizarPrecio(double porcentajeAumento) {
        if (porcentajeAumento > 0) {
            this.precio = this.precio + (this.precio * (porcentajeAumento / 100.0));
        }
    }

    // VERSIÓN 2: Recibe dos argumentos de tipo double (nuevo precio base y costo de
    // empaque)
    // Se usa cuando el proveedor cambia los costos fijos de la fabricación
    // del empaque individual de las bolsas, requiriendo asignar un nuevo
    // precio base y sumarle de forma exacta el costo del empaquetado.
    public void actualizarPrecio(double nuevoPrecioBase, double costoEmpaque) {
        if (nuevoPrecioBase > 0 && costoEmpaque >= 0) {
            this.precio = nuevoPrecioBase + costoEmpaque;
        }
    }

    // 2. POLIMORFISMO DINÁMICO
    // Comportamiento general: Calcula el valor bruto de la mercancía guardada en
    // almacén.
    public double calcularMonto(int cantidad) {
        return this.precio * cantidad;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        if (idProducto > 0)
            this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty())
            this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio > 0)
            this.precio = precio;
    }

    public int getPiezasPorCarton() {
        return piezasPorCarton;
    }

    public void setPiezasPorCarton(int piezasPorCarton) {
        if (piezasPorCarton > 0)
            this.piezasPorCarton = piezasPorCarton;
    }
}