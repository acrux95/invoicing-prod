package code.acrux95.facturacion_prod.repository;

import code.acrux95.facturacion_prod.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
