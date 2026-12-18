CREATE TABLE employees (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    
    department_id UUID NOT NULL 
        REFERENCES departments(id)
        ON DELETE SET NULL,  
    
    first_name VARCHAR(150) NOT NULL, 
    last_name VARCHAR(150) NOT NULL, 
    email VARCHAR(255) NOT NULL, 
    phone_number VARCHAR(11),
    job_title VARCHAR(150), 
    employment_type VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL,
    
    hire_date DATE NOT NULL, 
    
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),

    CONSTRAINT uk_employee_email
        UNIQUE (email),

    CONSTRAINT chk_employee_employment_type
        CHECK (employment_type IN (
            'FULL_TIME',
            'PART_TIME',
            'CONTRACT', 
            'INTERN'
        )),

    CONSTRAINT chk_employee_status
        CHECK (status IN (
            'ACTIVE',
            'INACTIVE',
            'ON_LEAVE' 
        ))
);
