package code.acrux95.facturacion_prod.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ResponseInvoiceDetailDTO {
    private Integer productId;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal total;


}
