package com.example.OnlineFoodOrderingSystem.entity;



import com.example.OnlineFoodOrderingSystem.entity.enums.AddressType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Delivery/billing address associated with an Order.
 * Owning side: this table holds the order_id foreign key.
 */
@Entity
@Table(name = "order_addresses")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Owning side of the one-to-one relationship to Order.
     * We keep it simple by linking via FK order_id.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false, unique = true)
    private Order order;

    @NotBlank
    @Size(max = 150)
    @Column(name = "contact_name", nullable = false, length = 150)
    private String contactName;

    @NotBlank
    @Size(max = 20)
    @Column(name = "contact_phone", nullable = false, length = 20)
    private String contactPhone;

    @NotBlank
    @Size(max = 200)
    @Column(name = "address_line_1", nullable = false, length = 200)
    private String addressLine1;

    @Size(max = 200)
    @Column(name = "address_line_2", length = 200)
    private String addressLine2;

    @NotBlank
    @Size(max = 100)
    @Column(name = "city", nullable = false, length = 100)
    private String city;

    @Size(max = 100)
    @Column(name = "state", length = 100)
    private String state;

    @NotBlank
    @Size(max = 20)
    @Column(name = "postal_code", nullable = false, length = 20)
    private String postalCode;

    @NotBlank
    @Size(max = 100)
    @Column(name = "country", nullable = false, length = 100)
    private String country;

    /**
     * Optional lat/lng if you plan to integrate maps/geocoding.
     * Use as String for simplicity, or switch to BigDecimal if you prefer numeric precision.
     */
    @Column(name = "latitude", length = 50)
    private String latitude;

    @Column(name = "longitude", length = 50)
    private String longitude;

    @Enumerated(EnumType.STRING)
    @Column(name = "address_type", length = 20, nullable = false)
    private AddressType addressType = AddressType.DELIVERY;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.addressType == null) this.addressType = AddressType.DELIVERY;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
