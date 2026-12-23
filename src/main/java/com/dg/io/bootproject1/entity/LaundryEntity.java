package com.dg.io.bootproject1.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@Getter @Setter
@Entity
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "laundry")

public class LaundryEntity {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long idx;

    private String name;
    private String address;
//    private String latitude;
//    private String longitude;
    private int Dryer;
    private int Laundry;

    @Builder
    public LaundryEntity(String name,String address, int Dryer, int Laundry) {
        this.name = name;
        this.address = address;
        this.Dryer = Dryer;
        this.Laundry = Laundry;
    }
    @OneToMany(mappedBy = "laundry",cascade = CascadeType.PERSIST,orphanRemoval = true)
    private List<RateEntity> rate;

    public void addLaundryRate(RateEntity rateEntity){
        this.rate.add(rateEntity);
        rateEntity.setLaundry(this);
    }
    public void removeLaundryRate(RateEntity rateEntity){
        this.rate.remove(rateEntity);
        rateEntity.setLaundry(null);
    }

}


