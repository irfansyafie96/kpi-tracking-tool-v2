CREATE TABLE evaluations (
    id BIGSERIAL PRIMARY KEY,
    member_id BIGINT REFERENCES project_members(id) ON DELETE CASCADE,
    evaluator_id BIGINT REFERENCES users(id),
    final_score DECIMAL(3,2) CHECK (final_score >= 0 AND final_score <= 4),
    performance_rating VARCHAR(20),
    evaluation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_evaluations_member_id ON evaluations(member_id);
CREATE INDEX idx_evaluations_evaluator_id ON evaluations(evaluator_id);