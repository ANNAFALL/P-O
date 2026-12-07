package sn.unchk.springbootapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.springbootapp.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
