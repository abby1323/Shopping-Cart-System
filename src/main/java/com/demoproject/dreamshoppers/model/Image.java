package com.demoproject.dreamshoppers.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Blob;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Image {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String fileName;
    private String fileType;
    private String filePath;

    @Lob
    private Blob image;
    private String downloadURL;

    @ManyToOne
    @JoinColumn(name="product_id")
    private Product product;

}
