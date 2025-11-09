package Controller;

import Model.Persona;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Utilidades {
    
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/mm/yyyy");
    
    /**
     * Pausa la ejecución hasta que el usuario presione Enter
     */
    public static void pausar(Scanner scanner) {
        System.out.println("\nPresione Enter para continuar...");
        scanner.nextLine();
    }
    
    /**
     * Limpia la pantalla (simulado con saltos de línea)
     */
    public static void limpiarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
    
    /**
     * Imprime un separador visual
     */
    public static void imprimirSeparador() {
        System.out.println("═══════════════════════════════════════════════════════════════════════");
    }
    
    /**
     * Imprime un título centrado
     */
    public static void imprimirTitulo(String titulo) {
        imprimirSeparador();
        System.out.println("  " + titulo);
        imprimirSeparador();
    }
    
    /**
     * Convierte una cadena a LocalDate
     */
    public static LocalDate parsearFecha(String fechaStr) {
        try {
            return LocalDate.parse(fechaStr, FORMATO_FECHA);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
    
    /**
     * Formatea una fecha a String
     */
    public static String formatearFecha(LocalDate fecha) {
        return fecha.format(FORMATO_FECHA);
    }
    
    /**
     * Muestra una lista de personas en formato tabla
     */
    public static void mostrarListaPersonas(List<Persona> personas) {
        if (personas.isEmpty()) {
            System.out.println("\n⚠ No hay personas registradas");
            return;
        }
        
        System.out.println("\n┌─────┬──────────────────────────┬──────┬────────────┬──────────────────────────┐");
        System.out.println("│ ID  │ Nombre Completo          │ Edad │ Fecha Nac. │ Email                    │");
        System.out.println("├─────┼──────────────────────────┼──────┼────────────┼──────────────────────────┤");
        
        for (Persona p : personas) {
            System.out.printf("│ %-3d │ %-24s │ %-4d │ %-10s │ %-24s │%n",
                p.getId(),
                truncar(p.getNombreCompleto(), 24),
                p.getEdad(),
                formatearFecha(p.getFechaNacimiento()),
                truncar(p.getEmail(), 24)
            );
        }
        
        System.out.println("└─────┴──────────────────────────┴──────┴────────────┴──────────────────────────┘");
        System.out.println("Total de registros: " + personas.size());
    }
    
    /**
     * Muestra los detalles completos de una persona
     */
    public static void mostrarDetallesPersona(Persona persona) {
        if (persona == null) {
            System.out.println("\n⚠ Persona no encontrada");
            return;
        }
        
        System.out.println("\n╔═══════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                      DETALLES DE LA PERSONA                           ║");
        System.out.println("╠═══════════════════════════════════════════════════════════════════════╣");
        System.out.printf("║ ID:                 %-49d ║%n", persona.getId());
        System.out.printf("║ Nombre Completo:    %-49s ║%n", persona.getNombreCompleto());
        System.out.printf("║ Edad:               %-49d ║%n", persona.getEdad());
        System.out.printf("║ Fecha Nacimiento:   %-49s ║%n", formatearFecha(persona.getFechaNacimiento()));
        System.out.printf("║ Domicilio:          %-49s ║%n", persona.getDomicilio());
        System.out.printf("║ Teléfono:           %-49s ║%n", persona.getTelefono());
        System.out.printf("║ Email:              %-49s ║%n", persona.getEmail());
        System.out.println("╚═══════════════════════════════════════════════════════════════════════╝");
    }
    
    /**
     * Trunca un texto si excede la longitud máxima
     */
    private static String truncar(String texto, int maxLength) {
        if (texto == null) return "";
        if (texto.length() <= maxLength) return texto;
        return texto.substring(0, maxLength - 3) + "...";
    }
    
    /**
     * Lee un entero del usuario con validación
     */
    public static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("✗ Por favor ingrese un número válido");
            }
        }
    }
    
    /**
     * Lee una cadena no vacía del usuario
     */
    public static String leerCadena(Scanner scanner, String mensaje) {
        String input;
        do {
            System.out.print(mensaje);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("✗ Este campo no puede estar vacío");
            }
        } while (input.isEmpty());
        return input;
    }
}