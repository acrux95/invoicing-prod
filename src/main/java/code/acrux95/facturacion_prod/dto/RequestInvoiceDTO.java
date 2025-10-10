package code.acrux95.facturacion_prod.dto;

import lombok.Data;

import java.util.Set;

@Data
public class RequestInvoiceDTO {
    private Integer id;
    private String invoiceNumber;
    private Set<RequestInvoiceDetailDTO> invoiceDetails;
}
