package mx.edu.tecdesoftware.market_backend_2026_3_b.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table (name = "productos")

public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private  Integer IdProducto;

    private String nombre;


    @Column(name = "id_categoria")
    private String idCategoria;
    @Column(name = "codigo_barras")
    private String codigoBarra;
    @Column(name="cantidad_stock")
    private String cantidadStock;
    private Boolean estado;
    @Column(name = "precio_venta")
    private Double precioVenta;

    public Integer getIdProducto() {
        return IdProducto;
    }

    public void setIdProducto(Integer idProducto) {
        IdProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(String idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getCodigoBarra() {
        return codigoBarra;
    }

    public void setCodigoBarra(String codigoBarra) {
        this.codigoBarra = codigoBarra;
    }

    public String getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(String cantidadStock) {
        this.cantidadStock = cantidadStock;
    }

    public Boolean getEstado() {
        return estado;
    }

    //Relacion con categoria
    //muchos productos pueden permanecer a una categoria
    @ManyToOne
    @JoinColumn(name = "id_categoria",
    insertable = false, updatable = false)
    private Categoria categoria;

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(Double precioVenta) {
        this.precioVenta = precioVenta;
    }
}
