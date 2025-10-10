package code.acrux95.facturacion_prod.controller;

import code.acrux95.facturacion_prod.Service.InvoiceService;
import code.acrux95.facturacion_prod.dto.RequestInvoiceDTO;
import code.acrux95.facturacion_prod.dto.ResponseInvoiceDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/invoices")
public class InvoiceController {

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @PostMapping
    public ResponseInvoiceDTO save(@RequestBody RequestInvoiceDTO requestInvoiceDTO) {
        return invoiceService.save(requestInvoiceDTO);
    }

    @GetMapping
    public ResponseEntity<List<ResponseInvoiceDTO>> findAll(){
        List<ResponseInvoiceDTO> responseInvoiceDTOS = invoiceService.findAll();
        if(responseInvoiceDTOS.isEmpty())
            return ResponseEntity.noContent().build();
        return ResponseEntity.ok(responseInvoiceDTOS);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseInvoiceDTO> findById(@PathVariable Integer id){
        Optional <ResponseInvoiceDTO> invoice= invoiceService.findById(id);
        return invoice.map(
                ResponseEntity::ok
        ).orElseGet(
                ()->ResponseEntity.notFound().build()
        );
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id){
        invoiceService.deleteById(id);
    }
}
