package com.example.product.service;
import com.example.product.dto.ProductDTO;import java.math.BigDecimal;import java.util.List;
public interface ProductService { List<ProductDTO> all(); ProductDTO get(Integer id); ProductDTO create(ProductDTO dto); ProductDTO update(Integer id,ProductDTO dto); void delete(Integer id); List<ProductDTO> byPrice(BigDecimal min); List<ProductDTO> byCategory(String category); List<ProductDTO> topStock(int limit); }
