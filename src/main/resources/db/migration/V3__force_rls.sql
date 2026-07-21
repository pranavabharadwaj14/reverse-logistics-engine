-- Force RLS execution even for the table owners/superusers
ALTER TABLE rma_requests FORCE ROW LEVEL SECURITY;
ALTER TABLE rma_inspections FORCE ROW LEVEL SECURITY;