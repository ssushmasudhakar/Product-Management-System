package com.example.product.dto;
import jakarta.validation.constraints.*;import java.math.BigDecimal;
public class ProductDTO {
 private Integer productId;
 @NotBlank @Size(max=100) private String productName;
 @NotBlank @Size(max=50) private String category;
 @NotNull @DecimalMin(value="0.01") @Digits(integer=8,fraction=2) private BigDecimal price;
 @NotNull @Min(0) private Integer quantity;
 public Integer getProductId(){return productId;} public void setProductId(Integer id){productId=id;}
 public String getProductName(){return productName;} public void setProductName(String s){productName=s;}
 public String getCategory(){return category;} public void setCategory(String s){category=s;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal p){price=p;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer q){quantity=q;}
}
