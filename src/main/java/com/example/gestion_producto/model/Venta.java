package com.example.gestion_producto.model;

import jakarta.persistence.*; /*Es lo que permite trabajar con JPA (Java Persistence API).*/
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity //Esta clase es una entidad y representa una tabla en la base de datos.
@Table(name = "venta") //Indica el nombre real de la tabla en la base de datos
@Getter @Setter //obtiene - modifica
@NoArgsConstructor //Constructor vacío
@AllArgsConstructor //Constructor con todos los atributos


public class Venta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//- El ID se genera automáticamente  -La base de datos lo autoincrementa
    private Long id;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false)
    private BigDecimal total;
}


   /* @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL)
    private List<DetalleVenta> detalles;
    /* - @OneToMany = Una Venta tiene muchos DetalleVenta.

       - mappedBy = Significa que la relación es manejada desde la clase DetalleVenta.
            O sea:
            La tabla detalle_venta tendrá la clave foránea.

       - cascade = CascadeType.ALL = Significa:
            Si guardas una Venta → también guarda sus detalles
            Si eliminas una Venta → también elimina sus detalles
     */

