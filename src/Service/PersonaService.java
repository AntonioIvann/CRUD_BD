package Service;

import Repository.PersonaRepository;
import Model.Persona;
import Util.Validador;

import java.time.LocalDate;
import java.util.List;

public class PersonaService {
    private PersonaRepository personaDAO;
    
    public PersonaService() {
        this.personaDAO = new PersonaRepository();
    }
    
    /**
     * Registra una nueva persona con validaciones
     */
    public boolean registrarPersona(String nombreCompleto, int edad, LocalDate fechaNacimiento,
                                   String domicilio, String telefono, String email) {
        
        // Validaciones
        if (!Validador.validarNombre(nombreCompleto)) {
            System.out.println("✗ Nombre inválido");
            return false;
        }
        
        if (!Validador.validarEdad(edad)) {
            System.out.println("✗ Edad inválida (debe estar entre 0 y 150)");
            return false;
        }
        
        if (!Validador.validarFechaNacimiento(fechaNacimiento)) {
            System.out.println("✗ Fecha de nacimiento inválida");
            return false;
        }
        
        if (!Validador.validarEmail(email)) {
            System.out.println("✗ Email inválido");
            return false;
        }
        
        if (!Validador.validarTelefono(telefono)) {
            System.out.println("✗ Teléfono inválido");
            return false;
        }
        
        // Crear y guardar persona
        Persona persona = new Persona(nombreCompleto, edad, fechaNacimiento, domicilio, telefono, email);
        return personaDAO.insertar(persona);
    }
    
    /**
     * Obtiene todas las personas
     */
    public List<Persona> listarTodasLasPersonas() {
        return personaDAO.obtenerTodas();
    }
    
    /**
     * Busca una persona por ID
     */
    public Persona buscarPersonaPorId(int id) {
        return personaDAO.buscarPorId(id);
    }
    
    /**
     * Busca personas por nombre
     */
    public List<Persona> buscarPersonasPorNombre(String nombre) {
        return personaDAO.buscarPorNombre(nombre);
    }
    
    /**
     * Actualiza los datos de una persona
     */
    public boolean actualizarPersona(int id, String nombreCompleto, int edad, LocalDate fechaNacimiento,
                                    String domicilio, String telefono, String email) {
        
        // Validaciones
        if (!Validador.validarNombre(nombreCompleto)) {
            System.out.println("✗ Nombre inválido");
            return false;
        }
        
        if (!Validador.validarEdad(edad)) {
            System.out.println("✗ Edad inválida");
            return false;
        }
        
        if (!Validador.validarFechaNacimiento(fechaNacimiento)) {
            System.out.println("✗ Fecha de nacimiento inválida");
            return false;
        }
        
        if (!Validador.validarEmail(email)) {
            System.out.println("✗ Email inválido");
            return false;
        }
        
        if (!Validador.validarTelefono(telefono)) {
            System.out.println("✗ Teléfono inválido");
            return false;
        }
        
        Persona persona = new Persona(nombreCompleto, edad, fechaNacimiento, domicilio, telefono, email);
        persona.setId(id);
        return personaDAO.actualizar(persona);
    }
    
    /**
     * Elimina una persona
     */
    public boolean eliminarPersona(int id) {
        return personaDAO.eliminar(id);
    }
    
    /**
     * Obtiene el total de personas registradas
     */
    public int obtenerTotalPersonas() {
        return personaDAO.contarTotal();
    }
}