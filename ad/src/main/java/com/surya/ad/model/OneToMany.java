package com.surya.ad.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;

/**
 * oneToMany
 */
public @interface OneToMany {

    public FetchType fetch();

    public String mappedBy();

    public CascadeType cascade();

}
