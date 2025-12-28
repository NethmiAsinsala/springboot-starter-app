package edu.icet.ecom.model;

import lombok.*;


@Setter
@Getter
@AllArgsConstructor
@ToString
@NoArgsConstructor

public class Product {
    private String name;
    private String description;
    private double price;
}
