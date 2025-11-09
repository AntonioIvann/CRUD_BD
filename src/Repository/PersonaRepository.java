package Repository;

import Config.JDBC;
import Model.Persona;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PersonaRepository {
    
    /**
     * Inserta una nueva persona en la base de datos
     */
    public boolean insertar(Persona persona) {
        String sql = "INSERT INTO personas (nombre_completo, edad, fecha_nacimiento, domicilio, telefono, email) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = JDBC.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, persona.getNombreCompleto());
            pstmt.setInt(2, persona.getEdad());
            pstmt.setDate(3, Date.valueOf(persona.getFechaNacimiento()));
            pstmt.setString(4, persona.getDomicilio());
            pstmt.setString(5, persona.getTelefono());
            pstmt.setString(6, persona.getEmail());
            
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.err.println("✗ Error al insertar persona: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtiene todas las personas de la base de datos
     */
    public List<Persona> obtenerTodas() {
        List<Persona> personas = new ArrayList<>();
        String sql = "SELECT * FROM personas ORDER BY id";
        
        try (Connection conn = JDBC.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Persona persona = mapearResultSet(rs);
                personas.add(persona);
            }
            
        } catch (SQLException e) {
            System.err.println("✗ Error al obtener personas: " + e.getMessage());
        }
        
        return personas;
    }
    
    /**
     * Busca una persona por ID
     */
    public Persona buscarPorId(int id) {
        String sql = "SELECT * FROM personas WHERE id = ?";
        
        try (Connection conn = JDBC.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapearResultSet(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("✗ Error al buscar persona: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Busca personas por nombre (búsqueda parcial)
     */
    public List<Persona> buscarPorNombre(String nombre) {
        List<Persona> personas = new ArrayList<>();
        String sql = "SELECT * FROM personas WHERE LOWER(nombre_completo) LIKE LOWER(?) ORDER BY nombre_completo";
        
        try (Connection conn = JDBC.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + nombre + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                personas.add(mapearResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("✗ Error al buscar por nombre: " + e.getMessage());
        }
        
        return personas;
    }
    
    /**
     * Actualiza los datos de una persona
     */
    public boolean actualizar(Persona persona) {
        String sql = "UPDATE personas SET nombre_completo = ?, edad = ?, fecha_nacimiento = ?, " +
                     "domicilio = ?, telefono = ?, email = ? WHERE id = ?";
        
        try (Connection conn = JDBC.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, persona.getNombreCompleto());
            pstmt.setInt(2, persona.getEdad());
            pstmt.setDate(3, Date.valueOf(persona.getFechaNacimiento()));
            pstmt.setString(4, persona.getDomicilio());
            pstmt.setString(5, persona.getTelefono());
            pstmt.setString(6, persona.getEmail());
            pstmt.setInt(7, persona.getId());
            
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.err.println("✗ Error al actualizar persona: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Elimina una persona por ID
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM personas WHERE id = ?";
        
        try (Connection conn = JDBC.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.err.println("✗ Error al eliminar persona: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Cuenta el total de personas registradas
     */
    public int contarTotal() {
        String sql = "SELECT COUNT(*) FROM personas";
        
        try (Connection conn = JDBC.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            System.err.println("✗ Error al contar personas: " + e.getMessage());
        }
        
        return 0;
    }
    
    /**
     * Mapea un ResultSet a un objeto Persona
     */
    private Persona mapearResultSet(ResultSet rs) throws SQLException {
        Persona persona = new Persona();
        persona.setId(rs.getInt("id"));
        persona.setNombreCompleto(rs.getString("nombre_completo"));
        persona.setEdad(rs.getInt("edad"));
        persona.setFechaNacimiento(rs.getDate("fecha_nacimiento").toLocalDate());
        persona.setDomicilio(rs.getString("domicilio"));
        persona.setTelefono(rs.getString("telefono"));
        persona.setEmail(rs.getString("email"));
        
        Timestamp timestamp = rs.getTimestamp("fecha_registro");
        if (timestamp != null) {
            persona.setFechaRegistro(timestamp.toLocalDateTime());
        }
        
        return persona;
    }
}