package UI;

import Model.Persona;
import Service.PersonaService;
import Controller.Utilidades;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private Scanner scanner;
    private PersonaService personaService;
    
    public Menu() {
        this.scanner = new Scanner(System.in);
        this.personaService = new PersonaService();
    }
    
    /**
     * Muestra el menú principal
     */
    public void mostrarMenuPrincipal() {
        int opcion;
        
        do {
            Utilidades.limpiarPantalla();
            Utilidades.imprimirTitulo("SISTEMA DE GESTIÓN DE PERSONAS");
            
            System.out.println("\n┌─────────────────────────────────────────┐");
            System.out.println("│  1. Agregar nueva persona               │");
            System.out.println("│  2. Consultar todas las personas        │");
            System.out.println("│  3. Buscar persona por ID               │");
            System.out.println("│  4. Buscar persona por nombre           │");
            System.out.println("│  5. Actualizar información de persona   │");
            System.out.println("│  6. Eliminar persona                    │");
            System.out.println("│  7. Estadísticas                        │");
            System.out.println("│  0. Salir                               │");
            System.out.println("└─────────────────────────────────────────┘");
            
            opcion = Utilidades.leerEntero(scanner, "\n➤ Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                    agregarPersona();
                    break;
                case 2:
                    consultarTodasLasPersonas();
                    break;
                case 3:
                    buscarPersonaPorId();
                    break;
                case 4:
                    buscarPersonaPorNombre();
                    break;
                case 5:
                    actualizarPersona();
                    break;
                case 6:
                    eliminarPersona();
                    break;
                case 7:
                    mostrarEstadisticas();
                    break;
                case 0:
                    System.out.println("\n✓ ¡Hasta luego!");
                    break;
                default:
                    System.out.println("\n✗ Opción inválida");
                    Utilidades.pausar(scanner);
            }
            
        } while (opcion != 0);
    }
    
    /**
     * Opción 1: Agregar nueva persona
     */
    private void agregarPersona() {
        Utilidades.limpiarPantalla();
        Utilidades.imprimirTitulo("AGREGAR NUEVA PERSONA");
        
        String nombre = Utilidades.leerCadena(scanner, "\nNombre completo: ");
        int edad = Utilidades.leerEntero(scanner, "Edad: ");
        
        LocalDate fechaNacimiento = null;
        while (fechaNacimiento == null) {
            String fechaStr = Utilidades.leerCadena(scanner, "Fecha de nacimiento (dd/mm/yyyy): ");
            fechaNacimiento = Utilidades.parsearFecha(fechaStr);
            if (fechaNacimiento == null) {
                System.out.println("✗ Formato de fecha inválido. Use dd/mm/yyyy");
            }
        }
        
        String domicilio = Utilidades.leerCadena(scanner, "Domicilio: ");
        String telefono = Utilidades.leerCadena(scanner, "Teléfono (10 dígitos): ");
        String email = Utilidades.leerCadena(scanner, "Email: ");
        
        boolean exito = personaService.registrarPersona(nombre, edad, fechaNacimiento, domicilio, telefono, email);
        
        if (exito) {
            System.out.println("\n✓ Persona agregada exitosamente");
        } else {
            System.out.println("\n✗ Error al agregar persona. Verifique los datos ingresados.");
        }
        
        Utilidades.pausar(scanner);
    }
    
    /**
     * Opción 2: Consultar todas las personas
     */
    private void consultarTodasLasPersonas() {
        Utilidades.limpiarPantalla();
        Utilidades.imprimirTitulo("LISTADO DE TODAS LAS PERSONAS");
        
        List<Persona> personas = personaService.listarTodasLasPersonas();
        Utilidades.mostrarListaPersonas(personas);
        
        Utilidades.pausar(scanner);
    }
    
    /**
     * Opción 3: Buscar persona por ID
     */
    private void buscarPersonaPorId() {
        Utilidades.limpiarPantalla();
        Utilidades.imprimirTitulo("BUSCAR PERSONA POR ID");
        
        int id = Utilidades.leerEntero(scanner, "\nIngrese el ID de la persona: ");
        Persona persona = personaService.buscarPersonaPorId(id);
        
        Utilidades.mostrarDetallesPersona(persona);
        Utilidades.pausar(scanner);
    }
    
    /**
     * Opción 4: Buscar persona por nombre
     */
    private void buscarPersonaPorNombre() {
        Utilidades.limpiarPantalla();
        Utilidades.imprimirTitulo("BUSCAR PERSONA POR NOMBRE");
        
        String nombre = Utilidades.leerCadena(scanner, "\nIngrese el nombre a buscar: ");
        List<Persona> personas = personaService.buscarPersonasPorNombre(nombre);
        
        Utilidades.mostrarListaPersonas(personas);
        Utilidades.pausar(scanner);
    }
    
    /**
     * Opción 5: Actualizar información de persona
     */
    private void actualizarPersona() {
        Utilidades.limpiarPantalla();
        Utilidades.imprimirTitulo("ACTUALIZAR INFORMACIÓN DE PERSONA");
        
        int id = Utilidades.leerEntero(scanner, "\nIngrese el ID de la persona a actualizar: ");
        Persona personaExistente = personaService.buscarPersonaPorId(id);
        
        if (personaExistente == null) {
            System.out.println("\n✗ Persona no encontrada");
            Utilidades.pausar(scanner);
            return;
        }
        
        System.out.println("\n--- Datos actuales ---");
        Utilidades.mostrarDetallesPersona(personaExistente);
        
        System.out.println("\n--- Ingrese los nuevos datos ---");
        String nombre = Utilidades.leerCadena(scanner, "Nombre completo: ");
        int edad = Utilidades.leerEntero(scanner, "Edad: ");
        
        LocalDate fechaNacimiento = null;
        while (fechaNacimiento == null) {
            String fechaStr = Utilidades.leerCadena(scanner, "Fecha de nacimiento (dd/mm/yyyy): ");
            fechaNacimiento = Utilidades.parsearFecha(fechaStr);
            if (fechaNacimiento == null) {
                System.out.println("✗ Formato de fecha inválido. Use dd/mm/yyyy");
            }
        }
        
        String domicilio = Utilidades.leerCadena(scanner, "Domicilio: ");
        String telefono = Utilidades.leerCadena(scanner, "Teléfono (10 dígitos): ");
        String email = Utilidades.leerCadena(scanner, "Email: ");
        
        boolean exito = personaService.actualizarPersona(id, nombre, edad, fechaNacimiento, domicilio, telefono, email);
        
        if (exito) {
            System.out.println("\n✓ Persona actualizada exitosamente");
        } else {
            System.out.println("\n✗ Error al actualizar persona");
        }
        
        Utilidades.pausar(scanner);
    }
    
    /**
     * Opción 6: Eliminar persona
     */
    private void eliminarPersona() {
        Utilidades.limpiarPantalla();
        Utilidades.imprimirTitulo("ELIMINAR PERSONA");
        
        int id = Utilidades.leerEntero(scanner, "\nIngrese el ID de la persona a eliminar: ");
        Persona persona = personaService.buscarPersonaPorId(id);
        
        if (persona == null) {
            System.out.println("\n✗ Persona no encontrada");
            Utilidades.pausar(scanner);
            return;
        }
        
        Utilidades.mostrarDetallesPersona(persona);
        
        System.out.print("\n¿Está seguro de eliminar esta persona? (S/N): ");
        String confirmacion = scanner.nextLine().trim().toUpperCase();
        
        if (confirmacion.equals("S")) {
            boolean exito = personaService.eliminarPersona(id);
            if (exito) {
                System.out.println("\n✓ Persona eliminada exitosamente");
            } else {
                System.out.println("\n✗ Error al eliminar persona");
            }
        } else {
            System.out.println("\n⚠ Operación cancelada");
        }
        
        Utilidades.pausar(scanner);
    }
    
    /**
     * Opción 7: Mostrar estadísticas
     */
    private void mostrarEstadisticas() {
        Utilidades.limpiarPantalla();
        Utilidades.imprimirTitulo("ESTADÍSTICAS DEL SISTEMA");
        
        int total = personaService.obtenerTotalPersonas();
        
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║         ESTADÍSTICAS GENERALES        ║");
        System.out.println("╠═══════════════════════════════════════╣");
        System.out.printf("║ Total de personas registradas: %-5d ║%n", total);
        System.out.println("╚═══════════════════════════════════════╝");
        
        Utilidades.pausar(scanner);
    }
    
    /**
     * Cierra el scanner
     */
    public void cerrar() {
        if (scanner != null) {
            scanner.close();
        }
    }
}