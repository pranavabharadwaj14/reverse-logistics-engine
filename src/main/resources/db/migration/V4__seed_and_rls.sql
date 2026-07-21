-- 1. Seed Initial Master Tenants
INSERT INTO tenants (id, name) VALUES ('tenant-a', 'Brand A (Nike)') ON CONFLICT (id) DO NOTHING;
INSERT INTO tenants (id, name) VALUES ('tenant-b', 'Brand B (Adidas)') ON CONFLICT (id) DO NOTHING;

-- 2. Drop old policies to prevent collision
DROP POLICY IF EXISTS rma_requests_tenant_isolation ON rma_requests;
DROP POLICY IF EXISTS rma_inspections_tenant_isolation ON rma_inspections;

-- 3. Apply bulletproof RLS policies
CREATE POLICY rma_requests_tenant_isolation ON rma_requests 
AS PERMISSIVE FOR ALL TO PUBLIC
USING (tenant_id = current_setting('app.current_tenant_id', true));

CREATE POLICY rma_inspections_tenant_isolation ON rma_inspections 
AS PERMISSIVE FOR ALL TO PUBLIC
USING (EXISTS (
    SELECT 1 FROM rma_requests r 
    WHERE r.id = rma_inspections.rma_id 
    AND r.tenant_id = current_setting('app.current_tenant_id', true)
));