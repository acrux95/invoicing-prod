package code.acrux95.facturacion_prod.repository;

import code.acrux95.facturacion_prod.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {

}
