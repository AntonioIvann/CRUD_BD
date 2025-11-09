import Config.JDBC;
import UI.Menu;

public class Usuarios {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                   SISTEMA DE GESTIÓN DE PERSONAS                      ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════════════╝");
        
        // Verificar conexión a la base de datos
        if (JDBC.getConnection() != null) {
            System.out.println("✓ Sistema iniciado correctamente\n");
            
            // Iniciar el menú
            Menu menu = new Menu();
            menu.mostrarMenuPrincipal();
            menu.cerrar();
            
            // Cerrar conexión
            JDBC.closeConnection();
        } else {
            System.err.println("✗ No se pudo conectar a la base de datos");
            System.err.println("✗ Verifique que PostgreSQL esté ejecutándose y las credenciales sean correctas");
        }
        
        System.out.println("\n✓ Programa finalizado");
    }
}