package code.acrux95.facturacion_prod.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDTO {
    private int id;
    private String name;
    private String description;
    private BigDecimal price;
}
