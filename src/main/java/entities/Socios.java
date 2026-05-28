package entities;

import jakarta.persistence.*;

import java.util.Collection;

@Entity
@Table(name = "socios")
public class Socios {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id_socio")
    private int idSocio;
    @Basic
    @Column(name = "nombre")
    private String nombre;
    @Basic
    @Column(name = "telefono")
    private String telefono;
    @Basic
    @Column(name = "correo")
    private String correo;
    @Basic
    @Column(name = "direccion")
    private String direccion;
    @OneToMany(mappedBy = "sociosByIdSocio")
    private Collection<Prestamos> prestamosByIdSocio;

    public int getIdSocio() {
        return idSocio;
    }

    public void setIdSocio(int idSocio) {
        this.idSocio = idSocio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Socios socios = (Socios) o;

        if (idSocio != socios.idSocio) return false;
        if (nombre != null ? !nombre.equals(socios.nombre) : socios.nombre != null) return false;
        if (telefono != null ? !telefono.equals(socios.telefono) : socios.telefono != null) return false;
        if (correo != null ? !correo.equals(socios.correo) : socios.correo != null) return false;
        if (direccion != null ? !direccion.equals(socios.direccion) : socios.direccion != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = idSocio;
        result = 31 * result + (nombre != null ? nombre.hashCode() : 0);
        result = 31 * result + (telefono != null ? telefono.hashCode() : 0);
        result = 31 * result + (correo != null ? correo.hashCode() : 0);
        result = 31 * result + (direccion != null ? direccion.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "Socios{" +
                "idSocio=" + idSocio +
                ", nombre='" + nombre + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correo='" + correo + '\'' +
                ", direccion='" + direccion + '\'' +
                '}';
    }

    public Collection<Prestamos> getPrestamosByIdSocio() {
        return prestamosByIdSocio;
    }

    public void setPrestamosByIdSocio(Collection<Prestamos> prestamosByIdSocio) {
        this.prestamosByIdSocio = prestamosByIdSocio;
    }
}
