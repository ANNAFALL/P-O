package sn.unchk.springbootapp.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "orders")
public class order {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDate date;
    private int quantity;
    private int totalPrice;

    @ManyToOne
    private Client client;

  @OneToMany(mappedBy = "order",cascade=CascadeType.ALL,orphanRemoval = true)
  private List<OrderDetails> orderDetails;


}
