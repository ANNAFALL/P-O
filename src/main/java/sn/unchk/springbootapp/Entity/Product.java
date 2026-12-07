package sn.unchk.springbootapp.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor

public class Product {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)

    private long id;

    @Column(nullable = false, unique= true)
    private String name;

    private int price;

    private Integer stock;

    @OneToMany(mappedBy = "product")
    private List<OrderDetails> orderDetails = new ArrayList<>();
}
