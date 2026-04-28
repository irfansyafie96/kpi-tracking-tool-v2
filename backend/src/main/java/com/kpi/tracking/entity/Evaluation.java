package com.kpi.tracking.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.math.BigDecimal;

@Entity
@Table(name = "evaluations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Evaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "member_id")
    private ProjectMembers projectMembers;

    @ManyToOne
    @JoinColumn(name = "evaluator_id")
    private Users users;

    @Column(name = "final_score", precision = 3, scale = 2)
    private BigDecimal finalScore;

    @Column(name = "performance_rating", length = 20)
    private String performanceRating;

    @CreatedDate
    @Column(name = "evaluation_date")
    private LocalDateTime evaluationDate;
}