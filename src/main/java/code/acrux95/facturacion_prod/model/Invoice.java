package code.acrux95.facturacion_prod.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "invoices")
@Setter
@Getter
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String invoiceNumber;
    private BigDecimal subTotal;
    private BigDecimal total;

    @Transient //Con esta anotacion indico que este atributo No se va a mapear como una columna no se persistira en BD
    private final double tax = 0.15; // 15% IVA

    @CreationTimestamp
    @Column(name = "date_created", columnDefinition = "datetime")
    private LocalDateTime dateCreated;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "invoice", orphanRemoval = true)
    private Set<InvoiceDetail> invoiceDetails;
}
