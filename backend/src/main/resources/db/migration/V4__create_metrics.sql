CREATE TABLE metrics (
    id BIGSERIAL PRIMARY KEY,
    kra_id BIGINT REFERENCES kras(id) ON DELETE CASCADE,
    metric_name VARCHAR(200) NOT NULL,
    weight DECIMAL(4,3) NOT NULL CHECK (weight > 0 AND weight <= 1),
    evidence_prompt TEXT
);

CREATE INDEX idx_metrics_kra_id ON metrics(kra_id);