package com.surya.ad.model;

import org.hibernate.annotations.ManyToAny;

import jakarta.annotation.Generated;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="orders")
@Getter
@Setter
@Builder
public class Order {
    @Id
    @Generated
    @column(length=30, nullable=false)
    private String orderNumber;
    @Enumerated(EnumType.STRING)
    private OrderStatus;
    @JoinColumn
    @ManyToMany(cascade={CascadeType.PERSIST,CascadeType.MERGE}, fetch=FetchType.LAZY)
    @JoinTable(name="order_products",join)
}
