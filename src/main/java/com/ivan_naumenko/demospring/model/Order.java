package com.ivan_naumenko.demospring.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Order {
    private Long id;
    private String productName;
    private Long amount;
}
