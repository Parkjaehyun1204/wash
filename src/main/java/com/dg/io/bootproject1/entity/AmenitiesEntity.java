package com.dg.io.bootproject1.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@ToString(exclude = "laundry")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "amenities")
@Entity
public class AmenitiesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "amenities_idx")
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "laundry_idx", nullable = false, unique = true)
    private LaundryEntity laundry;

    @Column(nullable = false)
    private boolean parking;

    @Column(nullable = false)
    private boolean wifi;

    @Column(nullable = false)
    private boolean toilet;

    @Column(nullable = false)
    private boolean loungetable;

    @Column(name = "air_conditioning", nullable = false)
    private boolean airConditioning;

    @Column(nullable = false)
    private boolean charging;

    @Column(name = "vending_machine", nullable = false)
    private boolean vendingMachine;

    @Builder
    public AmenitiesEntity(LaundryEntity laundry, boolean parking, boolean wifi, boolean toilet,
                           boolean loungetable, boolean airConditioning, boolean charging, boolean vendingMachine) {
        this.laundry = laundry;
        this.parking = parking;
        this.wifi = wifi;
        this.toilet = toilet;
        this.loungetable = loungetable;
        this.airConditioning = airConditioning;
        this.charging = charging;
        this.vendingMachine = vendingMachine;
    }
}
