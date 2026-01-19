### Assumption
If a `device` table is not present in the target environment, the `device_note.device_id` column is created **without** a foreign key constraint. The Liquibase changelog includes the FK step commented out; uncomment it only when the `device` table exists.
