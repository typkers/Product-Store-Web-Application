package com.example.productstore;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;
    private String code;
    @OneToMany(
            mappedBy = "category",
            cascade = CascadeType.REMOVE,
            orphanRemoval = true
    )
    @Builder.Default
    @JsonIgnore
    private List<Product> products = new ArrayList<>();

}

