package ec.edu.uce.pa.grupo.u2.pedido.domain.model;

import java.time.LocalDateTime;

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



/* 
@NamedQuery (name = "Pedido.buscarPorNumero", query = "SELECT p FROM Pedido p WHERE p.numero = :numero") // nombre de la consulta y la consulta en JPQL
@NamedQuery (name = "Pedido.buscarPorProducto", query = "SELECT p FROM Pedido p WHERE p.producto = :producto")
 */

@NamedQueries ({
    @NamedQuery (name = "Pedido.buscarPorNumero", query = "SELECT p FROM Pedido p WHERE p.numero = :numero"), // nombre de la consulta y la consulta en JPQL
    @NamedQuery (name = "Pedido.buscarPorProducto", query = "SELECT p FROM Pedido p WHERE p.producto = :producto")
})

@NamedNativeQueries ({
    @NamedNativeQuery (name = "Pedido.buscarPorNumeroNamedNative", query = "SELECT * FROM pedidos p WHERE p.pedd_numero = :numero", resultClass = Pedido.class), // nombre de la consulta y la consulta en SQL
    @NamedNativeQuery (name = "Pedido.buscarPorProductoNamedNative", query = "SELECT * FROM pedidos p WHERE p.pedd_producto = :producto", resultClass = Pedido.class)
})

@Entity // indica que esta clase sera administrada por Jakarta Persistence API
@Table(name = "pedidos") // nombre de la tabla en la base de datos
public class Pedido {

    @Id // nombre se la SequenceGenerator pedido_seq
    @SequenceGenerator(name = "pedido_seq", sequenceName = "pedd_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pedido_seq")
    @Column(name = "pedd_id") // nombre de la columna en la base de datos
    private Integer id;

    @Column(name = "pedd_producto") // nombre de la columna en la base de datos
    private String producto;

    @Column(name = "pedd_precio") // nombre de la columna en la base de datos
    private Double precio;

    @Column(name = "pedd_fecha")
    private LocalDateTime fecha;

    @Column(name = "pedd_numero")
    private String numero;
    // revisa como mapee mi clase Pedido, igualito debes hacer con las demas clases, menos con la clase Main
    // GETTERS Y SETTERS

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Pedido [id=" + id + ", producto=" + producto + ", precio=" + precio + ", fecha=" + fecha + "]";
    }

}
