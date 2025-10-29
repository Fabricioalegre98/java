import java.sql.*;
import java.util.Scanner;
import java.time.LocalDate;  // Para manejar fechas

public class Main {
    public static void main(String[] args) {
        DatabaseConnection.createTables();  // Crea las tablas si no existen

        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- Menú del Taller de Reparaciones ---");
            System.out.println("1. Registrar un nuevo cliente");
            System.out.println("2. Registrar un equipo para un cliente");
            System.out.println("3. Buscar clientes");
            System.out.println("4. Actualizar estado de un equipo");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();  // Limpiar buffer

            switch (opcion) {
                case 1:
                    registrarCliente(scanner);
                    break;
                case 2:
                    registrarEquipo(scanner);
                    break;
                case 3:
                    buscarClientes(scanner);
                    break;
                case 4:
                    actualizarEquipo(scanner);
                    break;
                case 5:
                    System.out.println("Saliendo del programa.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 5);
    }

    private static void registrarCliente(Scanner scanner) {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        Cliente cliente = new Cliente(nombre, apellido, telefono, email);
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(
                     "INSERT INTO Clientes (nombre, apellido, telefono, email) VALUES (?, ?, ?, ?)",
                     Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, cliente.getNombre());
            pstmt.setString(2, cliente.getApellido());
            pstmt.setString(3, cliente.getTelefono());
            pstmt.setString(4, cliente.getEmail());
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    cliente.setId(rs.getInt(1));
                    System.out.println("Cliente registrado: " + cliente);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al registrar cliente: " + e.getMessage());
        }
    }

    private static void registrarEquipo(Scanner scanner) {
        System.out.print("ID del cliente: ");
        int idCliente = scanner.nextInt();
        scanner.nextLine();  // Limpiar buffer
        System.out.print("Tipo de equipo (celular, consola, PC): ");
        String tipo = scanner.nextLine();
        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();
        System.out.print("Descripción del problema: ");
        String descripcion = scanner.nextLine();
        String fechaIngreso = LocalDate.now().toString();  // Fecha actual

        // Verificar si el cliente existe
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement("SELECT id FROM Clientes WHERE id = ?")) {
            pstmt.setInt(1, idCliente);
            ResultSet rs = pstmt.executeQuery();
            if (!rs.next()) {
                System.out.println("Error: No se encontró un cliente con el ID " + idCliente + ". No se puede registrar el equipo.");
                return;
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar el cliente: " + e.getMessage());
            return;
        }
        Equipo equipo = new Equipo(idCliente, tipo, modelo, descripcion, fechaIngreso);
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(
                     "INSERT INTO Equipos (id_cliente, tipo, modelo, descripcion_problema, fecha_ingreso) VALUES (?, ?, ?, ?, ?)",
                     Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, equipo.getIdCliente());
            pstmt.setString(2, equipo.getTipo());
            pstmt.setString(3, equipo.getModelo());
            pstmt.setString(4, equipo.getDescripcionProblema());
            pstmt.setString(5, equipo.getFechaIngreso());
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    equipo.setId(rs.getInt(1));
                    System.out.println("Equipo registrado: " + equipo);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al registrar equipo: " + e.getMessage());
        }
    }

    private static void buscarClientes(Scanner scanner) {
        System.out.print("Buscar por nombre: ");
        String nombre = scanner.nextLine();
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Clientes WHERE nombre LIKE ?")) {
            pstmt.setString(1, "%" + nombre + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Cliente cliente = new Cliente(rs.getString("nombre"), rs.getString("apellido"),
                        rs.getString("telefono"), rs.getString("email"));
                cliente.setId(rs.getInt("id"));
                System.out.println(cliente);
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar clientes: " + e.getMessage());
        }
    }

    private static void actualizarEquipo(Scanner scanner) {
        System.out.print("ID del equipo a actualizar: ");
        int idEquipo = scanner.nextInt();
        scanner.nextLine();  // Limpiar buffer
        System.out.print("Nuevo estado (ej: reparado): ");
        String nuevoEstado = scanner.nextLine();
        String fechaSalida = null;

        if (nuevoEstado.equalsIgnoreCase("reparado")) {
            fechaSalida = LocalDate.now().toString();
            System.out.println("El estado es 'reparado', se asignará la fecha de salida actual: " + fechaSalida);
        } else {
            System.out.print("Fecha de salida (YYYY-MM-DD): ");
            fechaSalida = scanner.nextLine();
        }

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(
                     "UPDATE Equipos SET estado = ?, fecha_salida = ? WHERE id = ?")) {
            pstmt.setString(1, nuevoEstado);
            pstmt.setString(2, fechaSalida);
            pstmt.setInt(3, idEquipo);
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("Equipo actualizado correctamente.");
            } else {
                System.out.println("No se encontró el equipo.");
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar equipo: " + e.getMessage());
        }
    }
}