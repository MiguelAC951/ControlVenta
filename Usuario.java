package dominio;

public class Usuario {
    private String matricula;
    private String nombre;
    private String tipoUsuario;

    public Usuario(String matricula, String nombre, String tipoUsuario) {
        setMatricula(matricula);
        setNombre(nombre);
        setTipoUsuario(tipoUsuario);
    }

    public boolean esDueno() {
        return this.tipoUsuario != null && this.tipoUsuario.equalsIgnoreCase("Dueño");
    }

    public boolean esAyudante() {
        return this.tipoUsuario != null && this.tipoUsuario.equalsIgnoreCase("Ayudante");
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        if (matricula != null && !matricula.trim().isEmpty())
            this.matricula = matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty())
            this.nombre = nombre;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        if (tipoUsuario != null && !tipoUsuario.trim().isEmpty())
            this.tipoUsuario = tipoUsuario;
    }
}