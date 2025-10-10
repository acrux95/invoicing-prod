package code.acrux95.facturacion_prod.Service;

import code.acrux95.facturacion_prod.dto.RequestInvoiceDTO;
import code.acrux95.facturacion_prod.dto.RequestInvoiceDetailDTO;
import code.acrux95.facturacion_prod.dto.ResponseInvoiceDTO;
import code.acrux95.facturacion_prod.model.Invoice;
import code.acrux95.facturacion_prod.model.InvoiceDetail;
import code.acrux95.facturacion_prod.model.Product;
import code.acrux95.facturacion_prod.repository.InvoiceRepository;
import code.acrux95.facturacion_prod.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public InvoiceService(InvoiceRepository invoiceRepository, ProductRepository productRepository, ModelMapper modelMapper) {
        this.invoiceRepository = invoiceRepository;
        this.productRepository = productRepository;
        this.modelMapper = modelMapper;
    }

    //obtener todas las facturas
    public List<ResponseInvoiceDTO> findAll() {
        return invoiceRepository.findAll().stream().map(
                invoice -> modelMapper.map(invoice, ResponseInvoiceDTO.class)
        ).collect(Collectors.toList());
    }

    //obtener facturas por id
    public Optional<ResponseInvoiceDTO> findById(int id) {
        return invoiceRepository.findById(id).map(
                invoice -> modelMapper.map(invoice, ResponseInvoiceDTO.class)
        );
    }

    // eliminar facturas por id
    public void deleteById(int id) {
        invoiceRepository.deleteById(id);
    }

    //Crear factura
    @Transactional
    // se hace todo el proceso en una sola transaccion, si no se guarda ya sea la factura o sus datos se hace rollback y no se guarda nada
    public ResponseInvoiceDTO save(RequestInvoiceDTO requestInvoiceDTO) {

        Invoice invoice = new Invoice();
        BigDecimal subtotalInvoice = BigDecimal.ZERO;
        Set<InvoiceDetail> details = new HashSet<>();

        invoice.setInvoiceNumber(requestInvoiceDTO.getInvoiceNumber());

        for(RequestInvoiceDetailDTO invoiceDetailDTO: requestInvoiceDTO.getInvoiceDetails()){
            //Product product = productRepository.findById(invoiceDetailDTO.getProductId()).get();
            Product product = productRepository.findById(invoiceDetailDTO.getProductId()).orElseThrow(
                    () -> new RuntimeException("Product not found")
            );

            BigDecimal totalProduct = product.getPrice().multiply(BigDecimal.valueOf(invoiceDetailDTO.getQuantity()));

            subtotalInvoice = subtotalInvoice.add(totalProduct);

            InvoiceDetail invoiceDetail = new InvoiceDetail();
            invoiceDetail.setProductId(invoiceDetailDTO.getProductId());
            invoiceDetail.setPrice(product.getPrice());
            invoiceDetail.setQuantity(invoiceDetailDTO.getQuantity());
            invoiceDetail.setTotal(totalProduct);
            invoiceDetail.setInvoice(invoice);

            details.add(invoiceDetail);
        }

        invoice.setInvoiceDetails(details);
        invoice.setSubTotal(subtotalInvoice);
        invoice.setTotal(subtotalInvoice.add(subtotalInvoice.multiply(BigDecimal.valueOf(invoice.getTax()))));

        Invoice savedInvoice = invoiceRepository.save(invoice);

        return modelMapper.map(savedInvoice, ResponseInvoiceDTO.class);
    }
}
