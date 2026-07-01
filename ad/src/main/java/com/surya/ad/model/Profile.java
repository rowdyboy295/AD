package com.surya.ad.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.column;
import lombok.Getter;
@Entity
@Table(name="Profiles")
@Getter
@Setter
public class Profile {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @column(nullable,false)
    private LocalDate dob;
    @column(length=10, nullable=false, unique=true)
    private String phoneNumber;
    @column(length=100, nullable=false)
    private String address;
    @column(length=200, nullable=false)
    private String bio;
}