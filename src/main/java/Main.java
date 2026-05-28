import dao.DAO;
import entities.Libros;
import entities.Prestamos;
import entities.Socios;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final DAO dao = new DAO();

    public static void main(String[] args) {
        menu();
    }

    private static void menu() {
        int opcion;

        do {
            System.out.println("\n=== MENU BIBLIOTECA ===");
            System.out.println("1. Listar elementos de una tabla");
            System.out.println("2. Añadir nuevo socio");
            System.out.println("3. Añadir nuevo préstamo");
            System.out.println("4. Listar préstamos por estado");
            System.out.println("5. Borrar libro");
            System.out.println("6. Mostrar préstamos de un socio");
            System.out.println("7. Número de préstamos por socio");
            System.out.println("8. Total generado por socio");
            System.out.println("9. Número total de días prestados por socio");
            System.out.println("10. Libro más prestado");
            System.out.println("11. Socios con préstamos activos");
            System.out.println("12. Libros con stock bajo");
            System.out.println("13. Número de préstamos por estado");
            System.out.println("14. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    listarTabla();
                    break;
                case 2:
                    insertarSocio();
                    break;
                case 3:
                    insertarPrestamo();
                    break;
                case 4:
                    listarPrestamosPorEstado();
                    break;
                case 5:
                    borrarLibro();
                    break;
                case 6:
                    mostrarPrestamosSocio();
                    break;
                case 7:
                    numeroPrestamosSocio();
                    break;
                case 8:
                    totalGeneradoSocios();
                    break;
                case 9:
                    totalDiasPrestadosSocio();
                    break;
                case 10:
                    libroMasPrestado();
                    break;
                case 11:
                    sociosConPrestamosActivos();
                    break;
                case 12:
                    librosConStockBajo();
                    break;
                case 13:
                    numeroPrestamosPorEstado();
                    break;
                case 14:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }

        } while (opcion != 14);
    }

    private static void listarTabla() {
        System.out.println("\n¿Qué tabla quieres listar?");
        System.out.println("1. Socios");
        System.out.println("2. Libros");
        System.out.println("3. Préstamos");
        System.out.print("Elige una tabla: ");

        int tabla = sc.nextInt();

        switch (tabla) {
            case 1:
                List<Socios> socios = dao.mostrarSocios();
                for (Socios s : socios) {
                    System.out.println(s);
                }
                break;

            case 2:
                List<Libros> libros = dao.mostrarLibros();
                for (Libros l : libros) {
                    System.out.println(l);
                }
                break;

            case 3:
                List<Prestamos> prestamos = dao.mostrarPrestamos();
                for (Prestamos p : prestamos) {
                    System.out.println(p);
                }
                break;

            default:
                System.out.println("Tabla no válida");
                break;
        }
    }

    private static void insertarSocio() {

        sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Teléfono: ");
        String telefono = sc.nextLine();

        System.out.print("Correo: ");
        String correo = sc.nextLine();

        System.out.print("Dirección: ");
        String direccion = sc.nextLine();

        Socios socio = new Socios();

        socio.setNombre(nombre);
        socio.setTelefono(telefono);
        socio.setCorreo(correo);
        socio.setDireccion(direccion);

        dao.insertarSocio(socio);
    }

    private static void insertarPrestamo() {

        sc.nextLine();

        System.out.print("Fecha (YYYY-MM-DD): ");
        String fechaTexto = sc.nextLine();

        java.sql.Date fecha =
                java.sql.Date.valueOf(fechaTexto);

        System.out.print("ID Socio: ");
        int idSocio = sc.nextInt();

        Socios socio =
                dao.buscarSocioPorId(idSocio);

        if (socio == null) {

            System.out.println("Socio no encontrado");
            return;

        }

        System.out.print("ID Libro: ");
        int idLibro = sc.nextInt();

        Libros libro =
                dao.buscarLibroPorId(idLibro);

        if (libro == null) {

            System.out.println("Libro no encontrado");
            return;

        }

        System.out.print("Días préstamo: ");
        int dias = sc.nextInt();

        sc.nextLine();

        System.out.print("Estado: ");
        String estado = sc.nextLine();

        Prestamos prestamo = new Prestamos();

        prestamo.setFecha(fecha);

        prestamo.setIdSocio(idSocio);
        prestamo.setIdLibro(idLibro);

        prestamo.setDias(dias);
        prestamo.setEstado(estado);

        prestamo.setSociosByIdSocio(socio);
        prestamo.setLibrosByIdLibro(libro);

        dao.insertarPrestamo(prestamo);

    }

    private static void listarPrestamosPorEstado() {

        sc.nextLine();

        System.out.print("Estado: ");
        String estado = sc.nextLine();

        List<Prestamos> prestamos =
                dao.prestamosPorEstado(estado);

        if (prestamos.isEmpty()) {
            System.out.println("No hay préstamos con ese estado");
        } else {
            for (Prestamos p : prestamos) {
                System.out.println(p);
            }
        }
    }

    private static void borrarLibro() {

        System.out.print("ID del libro a borrar: ");
        int idLibro = sc.nextInt();

        dao.borrarLibro(idLibro);
    }

    private static void mostrarPrestamosSocio() {

        System.out.print("ID Socio: ");
        int idSocio = sc.nextInt();

        List<Prestamos> prestamos =
                dao.prestamosDeSocio(idSocio);

        if (prestamos.isEmpty()) {
            System.out.println("Ese socio no tiene préstamos");
        } else {
            for (Prestamos p : prestamos) {
                System.out.println(p);
            }
        }
    }

    private static void numeroPrestamosSocio() {

        List<Object[]> resultados =
                dao.numeroPrestamosPorSocio();

        for (Object[] fila : resultados) {
            System.out.println(
                    "Socio ID: " + fila[0]
                            + " -> Préstamos: " + fila[1]
            );
        }
    }

    private static void totalGeneradoSocios() {

        List<Object[]> resultados =
                dao.totalGeneradoSocios();

        for (Object[] fila : resultados) {

            System.out.println(
                    "Socio ID: " + fila[0]
                            + " -> Total generado: " + fila[1]
            );

        }

    }

    private static void totalDiasPrestadosSocio() {

        List<Object[]> resultados =
                dao.totalDiasPrestadosSocio();

        for (Object[] fila : resultados) {

            System.out.println(
                    "Socio ID: " + fila[0]
                            + " -> Total días: " + fila[1]
            );

        }

    }

    private static void libroMasPrestado() {

        List<Object[]> resultados =
                dao.libroMasPrestado();

        for (Object[] fila : resultados) {
            System.out.println(
                    "Libro ID: " + fila[0]
                            + " -> Préstamos: " + fila[1]
            );
        }
    }

    private static void sociosConPrestamosActivos() {

        List<Socios> socios =
                dao.sociosConPrestamosActivos();

        for (Socios s : socios) {
            System.out.println(s);
        }
    }

    private static void librosConStockBajo() {

        List<Libros> libros =
                dao.librosConStockBajo();

        for (Libros l : libros) {
            System.out.println(l);
        }
    }

    private static void numeroPrestamosPorEstado() {

        List<Object[]> resultados =
                dao.numeroPrestamosPorEstado();

        for (Object[] fila : resultados) {
            System.out.println(
                    "Estado: " + fila[0]
                            + " -> Préstamos: " + fila[1]
            );
        }
    }
}
