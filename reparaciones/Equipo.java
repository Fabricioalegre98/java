public class Equipo {
    private int id;
    private int idCliente;
    private String tipo;  // Ej: "celular", "consola", "PC"
    private String modelo;
    private String descripcionProblema;
    private String fechaIngreso;
    private String fechaSalida;
    private String estado;  // Ej: "en reparación", "reparado"

    // Constructor
    public Equipo(int idCliente, String tipo, String modelo, String descripcionProblema, String fechaIngreso) {
        this.idCliente = idCliente;
        this.tipo = tipo;
        this.modelo = modelo;
        this.descripcionProblema = descripcionProblema;
        this.fechaIngreso = fechaIngreso;
        this.estado = "en reparación";  // Estado por defecto
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdCliente() { return idCliente; }
    public String getTipo() { return tipo; }
    public String getModelo() { return modelo; }
    public String getDescripcionProblema() { return descripcionProblema; }
    public String getFechaIngreso() { return fechaIngreso; }
    public String getFechaSalida() { return fechaSalida; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setFechaSalida(String fechaSalida) { this.fechaSalida = fechaSalida; }

    @Override
    public String toString() {
        return "Equipo [ID=" + id + ", ID_Cliente=" + idCliente + ", Tipo=" + tipo +
               ", Modelo=" + modelo + ", Descripción=" + descripcionProblema +
               ", Fecha Ingreso=" + fechaIngreso + ", Fecha Salida=" + (fechaSalida != null ? fechaSalida : "N/A") +
               ", Estado=" + estado + "]";
    }
}