package com.example.product.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="Products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="ProductID") private Integer productId;
 @Column(name="ProductName",length=100,nullable=false) private String productName;
 @Column(name="Category",length=50,nullable=false) private String category;
 @Column(name="Price",precision=10,scale=2,nullable=false) private BigDecimal price;
 @Column(name="Quantity",nullable=false) private Integer quantity;
 public Product(){}
 public Integer getProductId(){return productId;} public void setProductId(Integer id){productId=id;}
 public String getProductName(){return productName;} public void setProductName(String s){productName=s;}
 public String getCategory(){return category;} public void setCategory(String s){category=s;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal p){price=p;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer q){quantity=q;}
}
