package com.example.product.service;
import com.example.product.dto.ProductDTO;import com.example.product.entity.Product;import com.example.product.repository.ProductRepository;import org.springframework.stereotype.Service;import org.springframework.data.domain.PageRequest;import org.springframework.http.HttpStatus;import org.springframework.web.server.ResponseStatusException;import java.math.BigDecimal;import java.util.List;
@Service public class ProductServiceImpl implements ProductService {
 private final ProductRepository repo; public ProductServiceImpl(ProductRepository repo){this.repo=repo;}
 private ProductDTO dto(Product p){ProductDTO d=new ProductDTO();d.setProductId(p.getProductId());d.setProductName(p.getProductName());d.setCategory(p.getCategory());d.setPrice(p.getPrice());d.setQuantity(p.getQuantity());return d;}
 private Product entity(ProductDTO d){Product p=new Product();p.setProductName(d.getProductName().trim());p.setCategory(d.getCategory().trim());p.setPrice(d.getPrice());p.setQuantity(d.getQuantity());return p;}
 public List<ProductDTO> all(){return repo.findAll().stream().map(this::dto).toList();}
 public ProductDTO get(Integer id){return dto(repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found: "+id)));}
 public ProductDTO create(ProductDTO d){return dto(repo.save(entity(d)));}
 public ProductDTO update(Integer id,ProductDTO d){Product p=repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found: "+id));p.setProductName(d.getProductName().trim());p.setCategory(d.getCategory().trim());p.setPrice(d.getPrice());p.setQuantity(d.getQuantity());return dto(repo.save(p));}
 public void delete(Integer id){if(!repo.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found: "+id);repo.deleteById(id);}
 public List<ProductDTO> byPrice(BigDecimal min){return repo.findByPriceGreaterThanEqual(min).stream().map(this::dto).toList();}
 public List<ProductDTO> byCategory(String c){return repo.findByCategoryIgnoreCase(c).stream().map(this::dto).toList();}
 public List<ProductDTO> topStock(int n){if(n<1||n>100)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"limit must be 1 to 100");return repo.findAllByOrderByQuantityDesc(PageRequest.of(0,n)).stream().map(this::dto).toList();}
}
