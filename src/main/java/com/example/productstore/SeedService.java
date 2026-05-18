package com.example.productstore;

import com.example.productstore.security.User;
import com.example.productstore.security.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class SeedService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public SeedService(ProductRepository productRepository,
                       CategoryRepository categoryRepository,
                       UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void seed() {
        if (userRepository.findByUserName("admin").isEmpty()) {
            userRepository.save(new User(
                    null,
                    "admin",
                    passwordEncoder.encode("admin"),
                    true,
                    "ROLE_ADMIN"
            ));
        }

        if (userRepository.findByUserName("user").isEmpty()) {
            userRepository.save(new User(
                    null,
                    "user",
                    passwordEncoder.encode("user"),
                    true,
                    "ROLE_USER"
            ));
        }

        Category electronics = categoryRepository.findByName("Electronics")
                .orElseGet(() -> categoryRepository.save(
                        Category.builder().name("Electronics").code("ELEC").build()
                ));

        Category furniture = categoryRepository.findByName("Furniture")
                .orElseGet(() -> categoryRepository.save(
                        Category.builder().name("Furniture").code("FURN").build()
                ));

        if (!productRepository.existsByName("Laptop")) {
            productRepository.save(Product.builder()
                    .name("Laptop").weight(2.1).price(4200.0)
                    .category(electronics).build());
        }
        if (!productRepository.existsByName("iPhone")) {
            productRepository.save(Product.builder()
                    .name("iPhone").weight(0.3).price(2200.0)
                    .category(electronics).build());
        }
        if (!productRepository.existsByName("Desk")) {
            productRepository.save(Product.builder()
                    .name("Desk").weight(15.0).price(320.99)
                    .category(furniture).build());
        }
    }
}

