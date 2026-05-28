package entities;

import jakarta.persistence.*;

import java.sql.Date;

@Entity
@Table(name = "prestamos")
public class Prestamos {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id_prestamo")
    private int idPrestamo;
    @Basic
    @Column(name = "fecha")
    private Date fecha;
    @Basic
    @Column(name = "id_socio")
    private int idSocio;
    @Basic
    @Column(name = "id_libro")
    private int idLibro;
    @Basic
    @Column(name = "dias")
    private int dias;
    @Basic
    @Column(name = "estado")
    private String estado;
    @ManyToOne
    @JoinColumn(name = "id_socio", referencedColumnName = "id_socio", nullable = false, insertable = false, updatable = false)
    private Socios sociosByIdSocio;

    @ManyToOne
    @JoinColumn(name = "id_libro", referencedColumnName = "id_libro", nullable = false, insertable = false, updatable = false)
    private Libros librosByIdLibro;

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getIdSocio() {
        return idSocio;
    }

    public void setIdSocio(int idSocio) {
        this.idSocio = idSocio;
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Prestamos prestamos = (Prestamos) o;

        if (idPrestamo != prestamos.idPrestamo) return false;
        if (idSocio != prestamos.idSocio) return false;
        if (idLibro != prestamos.idLibro) return false;
        if (dias != prestamos.dias) return false;
        if (fecha != null ? !fecha.equals(prestamos.fecha) : prestamos.fecha != null) return false;
        if (estado != null ? !estado.equals(prestamos.estado) : prestamos.estado != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = idPrestamo;
        result = 31 * result + (fecha != null ? fecha.hashCode() : 0);
        result = 31 * result + idSocio;
        result = 31 * result + idLibro;
        result = 31 * result + dias;
        result = 31 * result + (estado != null ? estado.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "Prestamos{" +
                "idPrestamo=" + idPrestamo +
                ", fecha=" + fecha +
                ", idSocio=" + idSocio +
                ", idLibro=" + idLibro +
                ", dias=" + dias +
                ", estado='" + estado + '\'' +
                '}';
    }

    public Socios getSociosByIdSocio() {
        return sociosByIdSocio;
    }

    public void setSociosByIdSocio(Socios sociosByIdSocio) {
        this.sociosByIdSocio = sociosByIdSocio;
    }

    public Libros getLibrosByIdLibro() {
        return librosByIdLibro;
    }

    public void setLibrosByIdLibro(Libros librosByIdLibro) {
        this.librosByIdLibro = librosByIdLibro;
    }
}
