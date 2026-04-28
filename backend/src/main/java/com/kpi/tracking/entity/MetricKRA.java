package com.kpi.tracking.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "kras")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MetricKRA {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "kra_name", nullable = false, length = 100)
    private String kraName;

    @Column(name = "display_order")
    private int displayOrder;
}