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
}
