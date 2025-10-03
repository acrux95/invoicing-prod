package code.acrux95.facturacion_prod.Service;

import code.acrux95.facturacion_prod.dto.ProductDTO;
import code.acrux95.facturacion_prod.model.Product;
import code.acrux95.facturacion_prod.repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private  final ProductRepository productRepository;
    private  final ModelMapper modelMapper;

    public ProductService(ProductRepository productRepository, ModelMapper modelMapper) {
        this.productRepository = productRepository;
        this.modelMapper = modelMapper;
    }

    //save
    public ProductDTO save(ProductDTO productDTO) {
        Product product = modelMapper.map(productDTO, Product.class);
        return modelMapper.map(productRepository.save(product), ProductDTO.class);
    }

    //find all
    public List<ProductDTO> findAll() {
        return productRepository.findAll().stream().map(
                product -> {
                    return modelMapper.map(product, ProductDTO.class);
                }
        ).collect(Collectors.toList());
    }

    //find by Id
    public Optional<ProductDTO> findById(int id) {
        return productRepository.findById(id).map(
                product -> modelMapper.map(product, ProductDTO.class)
        );
    }

    // deleted by Id
    public boolean deleteById(int id) {
        return productRepository.findById(id).map(
                product -> {
                    productRepository.delete(product);
                    return true;
                }
        ).orElse(false);
    }

    //update
    public Optional<ProductDTO> update(ProductDTO productDTO) {
        Product product = modelMapper.map(productDTO, Product.class);
        return productRepository.findById(product.getId()).map(
                productDB -> {
                    productDB.setName(product.getName());
                    productDB.setDescription(product.getDescription());
                    productDB.setPrice(product.getPrice());
                    return modelMapper.map(productRepository.save(productDB), ProductDTO.class);
                }
        );
    }
}
