package com.example.quickstartt.product;
import jakarta.persistence.*;


@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private double price;

    public Product() {
    }
    public void setId(Long id){this.id = id;}
    public Long getId(){return id;}

    public String getName(){return name;}
    public void setName(String name){this.name =name;}

    public double getPrice(){return price;}
    public void setPrice(double price){this.price=price;}

}