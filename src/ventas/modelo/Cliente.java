
package ventas.modelo;

import java.time.LocalDate;

public final class Cliente {
    private final String codigo;
    private final String nombre;
    private final String apellido;
    private final String email;
    private final String telefono;
    private final LocalDate fechaRegistro;

    public Cliente(String codigo, String nombre, String apellido, String email,
                    String telefono, LocalDate fechaRegistro){
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.fechaRegistro = fechaRegistro;
    }

    /** Constructor para un cliente nuevo: la fecha de registro la pone la base de datos (CURDATE()). */
    public static Cliente nuevo(String codigo, String nombre, String apellido, String email, String telefono){
        return new Cliente(codigo, nombre, apellido, email, telefono, LocalDate.now());
    }

    public String getCodigo(){
        return codigo;
    }
    public String getNombre(){
        return nombre;
    }
    public String getApellido(){
        return apellido;
    }
    public String getEmail(){
        return email;
    }
    public String getTelefono(){
        return telefono;
    }
    public LocalDate getFechaRegistro(){
        return fechaRegistro;
    }

    public String getNombreCompleto(){
        return nombre + " " + apellido;
    }

    @Override
    public String toString(){
        return codigo + " - " + getNombreCompleto() + " - " + email + " - " + telefono + " - " + fechaRegistro;
    }
}
