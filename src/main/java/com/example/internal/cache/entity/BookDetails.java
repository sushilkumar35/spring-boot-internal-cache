package com.example.internal.cache.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDetails {
    @Id
    @GeneratedValue
    private Integer id;
    private String bookName;
    private String bookAuthor;
    private String bookDepartment;
    private String bookCost;
}
