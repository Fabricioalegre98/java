    import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection_Fabricio {
    private static final String URL = "jdbc:sqlite:taller.db";  // Nombre del archivo de la base de datos

    public static Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
            System.out.println("Conexión a la base de datos establecida.");
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }
        return conn;
    }

    public static void createTables() {
        String sqlClientes = "CREATE TABLE IF NOT EXISTS Clientes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "apellido TEXT," +
                "telefono TEXT," +
                "email TEXT" +
                ");";

        String sqlEquipos = "CREATE TABLE IF NOT EXISTS Equipos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_cliente INTEGER," +
                "tipo TEXT," +  // Ej: "celular", "consola", "PC"
                "modelo TEXT," +
                "descripcion_problema TEXT," +
                "fecha_ingreso TEXT," +  // Usa formato YYYY-MM-DD
                "fecha_salida TEXT," +
                "estado TEXT DEFAULT 'en reparación'," +  // Ej: "en reparación", "reparado"
                "FOREIGN KEY(id_cliente) REFERENCES Clientes(id)" +
                ");";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlClientes);
            stmt.execute(sqlEquipos);
            System.out.println("Tablas creadas o verificadas.");
        } catch (SQLException e) {
            System.out.println("Error al crear tablas: " + e.getMessage());
        }
    }
}
