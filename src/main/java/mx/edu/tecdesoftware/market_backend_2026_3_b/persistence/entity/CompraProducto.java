package mx.edu.tecdesoftware.market_backend_2026_3_b.persistence.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "compras_productos")

public class CompraProducto {
    @EmbeddedId
    private CompraProductoPK id;

    //unir la tabla de compras
    @ManyToOne
    @JoinColumn(name = "id_compra",  insertable = false, updatable = false )
    private mx.edu.tecdesoftware.market_backend.persistence.entity.Compra compra;

    @OneToMany(mappedBy = "compras")
    @JoinColumn(name = "id_producto",  insertable = false, updatable = false )
    private Producto producto;

    private Integer cantidad;
    private Double total;
    private Boolean estado;
}
