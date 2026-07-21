CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE tenants (
    id   VARCHAR PRIMARY KEY,
    name VARCHAR NOT NULL
);

CREATE TABLE rma_requests (
    id                   UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id            VARCHAR NOT NULL REFERENCES tenants (id),
    order_id             VARCHAR NOT NULL,
    customer_id          VARCHAR NOT NULL,
    status               VARCHAR NOT NULL,
    risk_score           NUMERIC(5, 2),
    routing_destination  VARCHAR
);

CREATE TABLE rma_inspections (
    id                  UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    rma_id              UUID NOT NULL REFERENCES rma_requests (id),
    checklist_results   JSONB NOT NULL DEFAULT '{}'::jsonb
);

ALTER TABLE rma_requests ENABLE ROW LEVEL SECURITY;
ALTER TABLE rma_inspections ENABLE ROW LEVEL SECURITY;

CREATE POLICY tenant_isolation_policy ON rma_requests
    USING (tenant_id = current_setting('app.current_tenant_id', true))
    WITH CHECK (tenant_id = current_setting('app.current_tenant_id', true));

CREATE POLICY tenant_isolation_policy ON rma_inspections
    USING (
        rma_id IN (
            SELECT id FROM rma_requests
            WHERE tenant_id = current_setting('app.current_tenant_id', true)
        )
    )
    WITH CHECK (
        rma_id IN (
            SELECT id FROM rma_requests
            WHERE tenant_id = current_setting('app.current_tenant_id', true)
        )
    );
