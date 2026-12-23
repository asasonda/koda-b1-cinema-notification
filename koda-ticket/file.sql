-- create DATABASE koda_ticket
-- create DATABASE koda_ticket_test

-- DROP DATABASE IF EXISTS koda_store;

-- DROP DATABASE IF EXISTS koda_ticket WITH (FORCE);


-- select tablename, indexname, indexdef from pg_indexes WHERE schemaname = 'public' and tablename = 'tickets'

DELETE FROM flyway_schema_history WHERE version = '12';