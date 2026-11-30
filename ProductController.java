package com.example.product.controller;
import com.example.product.dto.ProductDTO;import com.example.product.service.ProductService;import jakarta.validation.Valid;import org.springframework.web.bind.annotation.*;import org.springframework.http.ResponseEntity;import org.springframework.http.HttpStatus;import java.math.BigDecimal;import java.util.List;
@RestController @RequestMapping("/api/v1/products") @CrossOrigin
public class ProductController {private final ProductService service;public ProductController(ProductService s){service=s;}
 @GetMapping public List<ProductDTO> all(){return service.all();}
 @GetMapping("/{productId}") public ProductDTO get(@PathVariable Integer productId){return service.get(productId);}
 @PostMapping public ResponseEntity<ProductDTO> create(@Valid @RequestBody ProductDTO d){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(d));}
 @PutMapping("/{productId}") public ProductDTO update(@PathVariable Integer productId,@Valid @RequestBody ProductDTO d){return service.update(productId,d);}
 @DeleteMapping("/{productId}") public ResponseEntity<Void> delete(@PathVariable Integer productId){service.delete(productId);return ResponseEntity.noContent().build();}
 @GetMapping("/reports/price") public List<ProductDTO> price(@RequestParam BigDecimal minPrice){return service.byPrice(minPrice);}
 @GetMapping("/reports/category") public List<ProductDTO> category(@RequestParam String category){return service.byCategory(category);}
 @GetMapping("/reports/top-stock") public List<ProductDTO> top(@RequestParam(defaultValue="5") int limit){return service.topStock(limit);}
}
