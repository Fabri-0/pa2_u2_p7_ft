
package ec.edu.uce.pa.grupo.u2.pedido.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@NamedQueries({
    @NamedQuery(name = "Producto.buscarPorNombre", query = "SELECT p FROM Producto p WHERE p.nombre = :nombre"),
    @NamedQuery(name = "Producto.buscarPorStock", query = "SELECT p FROM Producto p WHERE p.stock = :stock")
})
@NamedNativeQueries({
    @NamedNativeQuery(name = "Producto.buscarPorNombreNamedNative", query = "SELECT * FROM productos p WHERE p.prod_nombre = :nombre", resultClass = Producto.class),
    @NamedNativeQuery(name = "Producto.buscarPorStockNamedNative", query = "SELECT * FROM productos p WHERE p.prod_stock = :stock", resultClass = Producto.class)
})
@Entity 
@Table(name = "productos") 
public class Producto {

    @Id 
    @SequenceGenerator(name = "producto_seq", sequenceName = "prod_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "producto_seq")
    @Column(name = "prod_id") 
    private Integer id;

    @Column(name = "prod_nombre") 
    private String nombre;

    @Column(name = "prod_descripcion") 
    private String descripcion;

    @Column(name = "prod_precio") 
    private Double precio;

    @Column(name = "prod_stock") 
    private Integer stock;

    // GETTERS Y SETTERS
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Producto [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", precio=" + precio
                + ", stock=" + stock + "]";
    }
}
