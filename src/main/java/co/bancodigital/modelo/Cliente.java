package co.bancodigital.modelo;

/**
 * Entidad que representa un cliente del Banco Digital.
 */
public class Cliente {
    private int id;
    private String nombres;
    private String apellidos;
    private String documento;
    private String correo;
    private String telefono;

    public Cliente() {
    }

    public Cliente(String nombres, String apellidos, String documento, String correo, String telefono) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.documento = documento;
        this.correo = correo;
        this.telefono = telefono;
    }

    public Cliente(int id, String nombres, String apellidos, String documento, String correo, String telefono) {
        this(nombres, apellidos, documento, correo, telefono);
        this.id = id;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public String toString() {
        return String.format("ID: %d | %s %s | Documento: %s | Correo: %s | Telefono: %s",
                id, nombres, apellidos, documento, correo, telefono);
    }
}
