package sn.unchk.springbootapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.springbootapp.Entity.order;

public interface OrderRepository extends JpaRepository<order, Long> {
}
