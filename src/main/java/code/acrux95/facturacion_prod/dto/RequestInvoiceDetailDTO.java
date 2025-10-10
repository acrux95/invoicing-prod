package code.acrux95.facturacion_prod.dto;

import lombok.Data;

@Data
public class RequestInvoiceDetailDTO {
    private Integer productId;
    private Integer quantity;
}

