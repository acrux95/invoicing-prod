package code.acrux95.facturacion_prod.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class ResponseInvoiceDTO {
    private Integer id;
    private String invoiceNumber;
    private BigDecimal subTotal;
    private BigDecimal total;
    private LocalDateTime dateCreated;
    private Set<ResponseInvoiceDetailDTO> invoiceDetails;
}
