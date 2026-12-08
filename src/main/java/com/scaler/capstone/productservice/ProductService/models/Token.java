package com.scaler.capstone.productservice.ProductService.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
public class Token extends BaseModel {
    @Column(name = "token_value")
    private String value;
    @ManyToOne
    private User user;
    private Date expiryAt;
}
