package code.acrux95.facturacion_prod.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "invoice_details")
@Setter
@Getter
public class InvoiceDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int productId;
    private int quantity;
    private BigDecimal price;
    private BigDecimal total;
    @CreationTimestamp
    @Column(name = "date_created", columnDefinition = "datetime")
    private LocalDateTime dateCreated;
    @ManyToOne
    @JsonIgnore
    private Invoice invoice;
}
