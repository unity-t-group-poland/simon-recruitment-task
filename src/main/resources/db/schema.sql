-- Skrypt uruchamiany przy starcie aplikacji i testow (spring.sql.init).
-- Przykladowa tabela startera: zastap ja wlasnym schematem zgodnym z wybranym wariantem.
-- Skrypt musi dac sie wykonac wielokrotnie na tej samej bazie (np. CREATE TABLE IF NOT EXISTS).
CREATE TABLE IF NOT EXISTS starter_example (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);