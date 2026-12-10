package sn.unchk.springbootapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.springbootapp.Entity.OrderDetails;

public interface OrderDetailsRepository extends JpaRepository<OrderDetails, Long> {
}
