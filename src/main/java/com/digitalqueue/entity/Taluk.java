package com.digitalqueue.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "taluk")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Taluk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "district_id", nullable = false)
    private District district;
}

