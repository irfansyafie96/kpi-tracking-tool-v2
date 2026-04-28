CREATE TABLE evaluation_details (
    id BIGSERIAL PRIMARY KEY,
    evaluation_id BIGINT REFERENCES evaluations(id) ON DELETE CASCADE,
    kra_name VARCHAR(100),
    metric_name VARCHAR(200),
    score_given INTEGER CHECK (score_given BETWEEN 1 AND 4),
    evidence_remarks TEXT
);

CREATE INDEX idx_evaluation_details_evaluation_id ON evaluation_details(evaluation_id);