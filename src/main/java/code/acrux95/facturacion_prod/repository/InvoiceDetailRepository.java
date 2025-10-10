package code.acrux95.facturacion_prod.repository;

import code.acrux95.facturacion_prod.model.InvoiceDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceDetailRepository extends JpaRepository<InvoiceDetail, Integer> {
}
