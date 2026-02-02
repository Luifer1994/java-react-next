--liquibase formatted sql

--changeset author:initial-schema
CREATE TABLE public.tenants (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    schema_prefix VARCHAR(255) NOT NULL,
    document_number VARCHAR(255),
    email VARCHAR(255)
);

CREATE TABLE public.users (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

CREATE TABLE public.users_tenants (
    user_id UUID NOT NULL,
    tenant_id UUID NOT NULL,
    PRIMARY KEY (user_id, tenant_id),
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES public.users(id),
    CONSTRAINT fk_tenant FOREIGN KEY (tenant_id) REFERENCES public.tenants(id)
);

CREATE TABLE public.products (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);
