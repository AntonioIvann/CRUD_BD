package Model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Persona {
    private int id;
    private String nombreCompleto;
    private int edad;
    private LocalDate fechaNacimiento;
    private String domicilio;
    private String telefono;
    private String email;
    private LocalDateTime fechaRegistro;
    
    // Constructor vacío
    public Persona() {}
    
    // Constructor completo
    public Persona(int id, String nombreCompleto, int edad, LocalDate fechaNacimiento, 
                   String domicilio, String telefono, String email, LocalDateTime fechaRegistro) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.fechaNacimiento = fechaNacimiento;
        this.domicilio = domicilio;
        this.telefono = telefono;
        this.email = email;
        this.fechaRegistro = fechaRegistro;
    }
    
    // Constructor sin ID (para insertar nuevos registros)
    public Persona(String nombreCompleto, int edad, LocalDate fechaNacimiento, 
                   String domicilio, String telefono, String email) {
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.fechaNacimiento = fechaNacimiento;
        this.domicilio = domicilio;
        this.telefono = telefono;
        this.email = email;
    }
    
    // Getters y Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    
    public int getEdad() {
        return edad;
    }
    
    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public String getDomicilio() {
        return domicilio;
    }
    
    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }
    
    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    @Override
    public String toString() {
        return String.format(
            "ID: %d | Nombre: %s | Edad: %d | Fecha Nac: %s | Domicilio: %s | Tel: %s | Email: %s",
            id, nombreCompleto, edad, fechaNacimiento, domicilio, telefono, email
        );
    }
}