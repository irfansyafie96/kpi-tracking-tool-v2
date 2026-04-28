package com.kpi.tracking.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "evaluation_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EvaluationDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "evaluation_id")
    private Evaluation evaluation;

    @Column(name = "kra_name", length = 100)
    private String kraName;

    @Column(name = "metric_name", length = 200)
    private String metricName;

    @Column(name = "score_given", nullable = false)
    private Integer scoreGiven;

    @Column(name = "evidence_remarks")
    private String evidenceRemarks;
}