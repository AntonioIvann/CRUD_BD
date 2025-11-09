package Util;

import java.time.LocalDate;
import java.util.regex.Pattern;

public class Validador {
    
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    
    private static final Pattern TELEFONO_PATTERN = 
        Pattern.compile("^[0-9]{10}$");
    
    /**
     * Valida que el nombre no esté vacío y tenga al menos 3 caracteres
     */
    public static boolean validarNombre(String nombre) {
        return nombre != null && !nombre.trim().isEmpty() && nombre.trim().length() >= 3;
    }
    
    /**
     * Valida que la edad esté entre 0 y 150
     */
    public static boolean validarEdad(int edad) {
        return edad >= 0 && edad <= 150;
    }
    
    /**
     * Valida que la fecha de nacimiento no sea futura
     */
    public static boolean validarFechaNacimiento(LocalDate fecha) {
        return fecha != null && !fecha.isAfter(LocalDate.now());
    }
    
    /**
     * Valida el formato del email
     */
    public static boolean validarEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }
    
    /**
     * Valida que el teléfono tenga 10 dígitos
     */
    public static boolean validarTelefono(String telefono) {
        return telefono != null && TELEFONO_PATTERN.matcher(telefono).matches();
    }
    
    /**
     * Valida que el domicilio no esté vacío
     */
    public static boolean validarDomicilio(String domicilio) {
        return domicilio != null && !domicilio.trim().isEmpty();
    }
}