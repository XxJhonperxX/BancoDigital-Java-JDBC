package co.bancodigital.principal;

import co.bancodigital.modelo.Cliente;
import co.bancodigital.servicio.ClienteServicio;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * Interfaz de consola para demostrar el CRUD del modulo de clientes.
 */
public class Aplicacion {
    private static final Scanner ENTRADA = new Scanner(System.in);
    private static final ClienteServicio SERVICIO = new ClienteServicio();

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("       BANCO DIGITAL - CLIENTES       ");
        System.out.println("======================================");
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            String opcion = ENTRADA.nextLine().trim();
            try {
                switch (opcion) {
                    case "1" -> registrarCliente();
                    case "2" -> listarClientes();
                    case "3" -> actualizarCliente();
                    case "4" -> eliminarCliente();
                    case "5" -> buscarCliente();
                    case "0" -> continuar = false;
                    default -> System.out.println("Opcion no valida. Intente nuevamente.");
                }
            } catch (SQLException e) {
                System.out.println("Error de base de datos: " + e.getMessage());
                System.out.println("Verifique que MySQL este activo y que la conexion este configurada.");
            } catch (IllegalArgumentException e) {
                System.out.println("Dato no valido: " + e.getMessage());
            }
            System.out.println();
        }
        System.out.println("Gracias por utilizar Banco Digital.");
    }

    private static void mostrarMenu() {
        System.out.println("\n1. Registrar cliente");
        System.out.println("2. Consultar todos los clientes");
        System.out.println("3. Actualizar cliente");
        System.out.println("4. Eliminar cliente");
        System.out.println("5. Buscar cliente por ID");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private static void registrarCliente() throws SQLException {
        Cliente cliente = leerDatosCliente();
        System.out.println(SERVICIO.registrar(cliente)
                ? "Cliente registrado correctamente." : "No fue posible registrar el cliente.");
    }

    private static void listarClientes() throws SQLException {
        List<Cliente> clientes = SERVICIO.listar();
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        clientes.forEach(System.out::println);
    }

    private static void actualizarCliente() throws SQLException {
        int id = leerEntero("ID del cliente que desea actualizar: ");
        Cliente cliente = leerDatosCliente();
        System.out.println(SERVICIO.actualizar(id, cliente)
                ? "Cliente actualizado correctamente." : "No se encontro el cliente.");
    }

    private static void eliminarCliente() throws SQLException {
        int id = leerEntero("ID del cliente que desea eliminar: ");
        System.out.println(SERVICIO.eliminar(id)
                ? "Cliente eliminado correctamente." : "No se encontro el cliente.");
    }

    private static void buscarCliente() throws SQLException {
        int id = leerEntero("ID del cliente que desea consultar: ");
        Cliente cliente = SERVICIO.buscar(id);
        System.out.println(cliente == null ? "No se encontro el cliente." : cliente);
    }

    private static Cliente leerDatosCliente() {
        System.out.print("Nombres: ");
        String nombres = ENTRADA.nextLine().trim();
        System.out.print("Apellidos: ");
        String apellidos = ENTRADA.nextLine().trim();
        System.out.print("Documento: ");
        String documento = ENTRADA.nextLine().trim();
        System.out.print("Correo: ");
        String correo = ENTRADA.nextLine().trim();
        System.out.print("Telefono: ");
        String telefono = ENTRADA.nextLine().trim();
        return new Cliente(nombres, apellidos, documento, correo, telefono);
    }

    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        try {
            return Integer.parseInt(ENTRADA.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Debe ingresar un ID numerico.");
        }
    }
}
