package in.ecommerce.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Setter
@Getter
@Table(name = "products")
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true , nullable = false , length = 100)
    private String name;

    @Column(length = 200 , nullable = false)
    private String description;

    @Column(nullable = false , precision =  12, scale = 2)
    private BigDecimal price;

    @Column(nullable = false , name = "stock_quantity")
    private Integer stockQuantity;

    @Column(name = "created_at" , updatable = false)
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @OneToMany(cascade =  CascadeType.ALL , fetch = FetchType.LAZY)
    private CartItem cartItem;

    @PrePersist
    public void onCreate() {
        this.createdAt = Instant.now();
    }
}
