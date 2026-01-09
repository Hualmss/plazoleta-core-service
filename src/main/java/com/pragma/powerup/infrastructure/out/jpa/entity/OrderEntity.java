package com.pragma.powerup.infrastructure.out.jpa.entity;


import com.pragma.powerup.domain.genericUtil.OrderStatus;
import com.pragma.powerup.domain.spi.RestaurantPersistencePort;
import lombok.*;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "pedido")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "id_cliente", nullable = false)
    private Long clientId;
    @Column(name = "id_empleado")
    private Long idEmpleado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_restaurante", nullable = false)
    private RestaurantEntity restaurant;

    @Column(name = "pin_seguridad", length = 10)
    private String pinSeguridad;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus estado;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<OrderDetailEntity> detalles;

}