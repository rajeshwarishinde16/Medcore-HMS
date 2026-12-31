ALTER TABLE refresh_tokens
    ALTER COLUMN id DROP IDENTITY IF EXISTS;

ALTER TABLE refresh_tokens
    ALTER COLUMN id DROP DEFAULT;

ALTER TABLE refresh_tokens
ALTER COLUMN id TYPE UUID USING gen_random_uuid();

ALTER TABLE refresh_tokens
    ALTER COLUMN id SET DEFAULT gen_random_uuid();