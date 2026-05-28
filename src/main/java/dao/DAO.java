package dao;

import entities.Libros;
import entities.Prestamos;
import entities.Socios;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class DAO {

    private EntityManagerFactory emf;
    private EntityManager em;

    public DAO() {

        emf = Persistence.createEntityManagerFactory("default");
        em = emf.createEntityManager();

    }

    // MOSTRAR SOCIOS
    public List<Socios> mostrarSocios() {

        return em.createQuery(
                "FROM Socios",
                Socios.class
        ).getResultList();

    }

    // MOSTRAR LIBROS
    public List<Libros> mostrarLibros() {

        return em.createQuery(
                "FROM Libros",
                Libros.class
        ).getResultList();

    }

    // MOSTRAR PRESTAMOS
    public List<Prestamos> mostrarPrestamos() {

        return em.createQuery(
                "FROM Prestamos",
                Prestamos.class
        ).getResultList();

    }

    public void insertarSocio(Socios socio) {

        em.getTransaction().begin();

        try {
            em.persist(socio);
            em.getTransaction().commit();
            System.out.println("Socio insertado correctamente");

        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Error al insertar socio");
        }
    }
//Creo primero buscarSocioPorId y buscarLibroporId para luego utilizarlos en las relaciones de insertarPrestamo en el Main
    public Socios buscarSocioPorId(int id) {

        return em.find(Socios.class, id);

    }

    public Libros buscarLibroPorId(int id) {

        return em.find(Libros.class, id);

    }

    public void insertarPrestamo(Prestamos prestamo) {

        em.getTransaction().begin();

        try {

            em.persist(prestamo);

            em.getTransaction().commit();

            System.out.println("Préstamo insertado correctamente");

        } catch (Exception e) {

            em.getTransaction().rollback();

            System.out.println("Error al insertar préstamo");

        }

    }

    public List<Prestamos> prestamosPorEstado(String estado) {

        return em.createQuery(
                        "FROM Prestamos WHERE estado = :estado",
                        Prestamos.class
                )
                .setParameter("estado", estado)
                .getResultList();
    }

    public void borrarLibro(int idLibro) {

        Libros libro = em.find(Libros.class, idLibro);

        if (libro == null) {
            System.out.println("Libro no encontrado");
            return;
        }

        em.getTransaction().begin();

        try {
            em.remove(libro);
            em.getTransaction().commit();
            System.out.println("Libro borrado correctamente");

        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Error al borrar libro. Puede que tenga préstamos asociados.");
        }
    }

    public List<Prestamos> prestamosDeSocio(int idSocio) {

        return em.createQuery(
                        "FROM Prestamos WHERE idSocio = :id",
                        Prestamos.class
                )
                .setParameter("id", idSocio)
                .getResultList();
    }

    public List<Object[]> numeroPrestamosPorSocio() {

        return em.createQuery(
                "SELECT idSocio, COUNT(*) " +
                        "FROM Prestamos " +
                        "GROUP BY idSocio",
                Object[].class
        ).getResultList();
    }

    public List<Object[]> totalGeneradoSocios() {

        return em.createQuery(
                "SELECT p.idSocio, " +
                        "SUM(l.precio * p.dias) " +
                        "FROM Prestamos p, Libros l " +
                        "WHERE p.idLibro = l.idLibro " +
                        "GROUP BY p.idSocio",
                Object[].class
        ).getResultList();
    }

    public List<Object[]> totalDiasPrestadosSocio() {

        return em.createQuery(
                "SELECT idSocio, SUM(dias) " +
                        "FROM Prestamos " +
                        "GROUP BY idSocio",
                Object[].class
        ).getResultList();

    }

    public List<Object[]> libroMasPrestado() {

        return em.createQuery(
                "SELECT idLibro, COUNT(*) " +
                        "FROM Prestamos " +
                        "GROUP BY idLibro " +
                        "ORDER BY COUNT(*) DESC",
                Object[].class
        ).getResultList();
    }

    public List<Socios> sociosConPrestamosActivos() {

        return em.createQuery(
                "SELECT DISTINCT s " +
                        "FROM Socios s, Prestamos p " +
                        "WHERE s.idSocio = p.idSocio " +
                        "AND p.estado = 'Activo'",
                Socios.class
        ).getResultList();
    }

    public List<Libros> librosConStockBajo() {

        return em.createQuery(
                "FROM Libros WHERE stock < 5",
                Libros.class
        ).getResultList();
    }

    public List<Object[]> numeroPrestamosPorEstado() {

        return em.createQuery(
                "SELECT estado, COUNT(*) " +
                        "FROM Prestamos " +
                        "GROUP BY estado",
                Object[].class
        ).getResultList();
    }

}
