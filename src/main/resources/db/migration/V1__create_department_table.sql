CREATE TABLE departments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    name VARCHAR(150) NOT NULL, 
    code VARCHAR(255) NOT NULL,
    description TEXT,
    location TEXT, 

    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),

    CONSTRAINT uk_department_name
        UNIQUE (name),

    CONSTRAINT uk_department_code
        UNIQUE (code)
);