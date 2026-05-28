package entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Collection;

@Entity
@Table(name = "libros")
public class Libros {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id_libro")
    private int idLibro;
    @Basic
    @Column(name = "titulo")
    private String titulo;
    @Basic
    @Column(name = "autor")
    private String autor;
    @Basic
    @Column(name = "precio")
    private BigDecimal precio;
    @Basic
    @Column(name = "stock")
    private int stock;
    @OneToMany(mappedBy = "librosByIdLibro")
    private Collection<Prestamos> prestamosByIdLibro;

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Libros libros = (Libros) o;

        if (idLibro != libros.idLibro) return false;
        if (stock != libros.stock) return false;
        if (titulo != null ? !titulo.equals(libros.titulo) : libros.titulo != null) return false;
        if (autor != null ? !autor.equals(libros.autor) : libros.autor != null) return false;
        if (precio != null ? !precio.equals(libros.precio) : libros.precio != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = idLibro;
        result = 31 * result + (titulo != null ? titulo.hashCode() : 0);
        result = 31 * result + (autor != null ? autor.hashCode() : 0);
        result = 31 * result + (precio != null ? precio.hashCode() : 0);
        result = 31 * result + stock;
        return result;
    }

    @Override
    public String toString() {
        return "Libros{" +
                "idLibro=" + idLibro +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }

    public Collection<Prestamos> getPrestamosByIdLibro() {
        return prestamosByIdLibro;
    }

    public void setPrestamosByIdLibro(Collection<Prestamos> prestamosByIdLibro) {
        this.prestamosByIdLibro = prestamosByIdLibro;
    }
}
