--liquibase formatted sql

-- changeset developer:notification_task
create table notification_task
(
id serial primary key,
chat_id bigint,
message text,
sent_at timestamp
);
