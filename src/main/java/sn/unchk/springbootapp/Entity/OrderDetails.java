package sn.unchk.springbootapp.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Entity
@Getter
@Setter
@NoArgsConstructor

public class OrderDetails {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)

    private long id;
    private int price;
    private int quantity;

    @ManyToOne
    @JoinColumn(name="order-id")
    private order order;

    @ManyToOne
    @JoinColumn(name="product-id")
    private Product product;



}
