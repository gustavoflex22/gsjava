-- Create companies table
CREATE TABLE companies (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(2000),
    street VARCHAR(255),
    city VARCHAR(100),
    state VARCHAR(50),
    zip_code VARCHAR(20),
    country VARCHAR(100),
    email VARCHAR(255),
    phone VARCHAR(50),
    website_url VARCHAR(255),
    employee_count INT,
    created_at DATETIME NOT NULL,
    updated_at DATETIME
);

-- Create professionals table
CREATE TABLE professionals (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    phone VARCHAR(50),
    bio VARCHAR(1000),
    employment_type VARCHAR(50),
    looking_for_opportunities BOOLEAN DEFAULT TRUE,
    created_at DATETIME NOT NULL,
    updated_at DATETIME
);

-- Create skills table
CREATE TABLE skills (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    description VARCHAR(500),
    difficulty_level VARCHAR(50)
);

-- Create opportunities table
CREATE TABLE opportunities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description VARCHAR(2000),
    company_id BIGINT NOT NULL,
    employment_type VARCHAR(50),
    salary_min DECIMAL(10,2),
    salary_max DECIMAL(10,2),
    is_remote BOOLEAN DEFAULT FALSE,
    is_inclusive BOOLEAN DEFAULT FALSE,
    status VARCHAR(50),
    created_at DATETIME NOT NULL,
    updated_at DATETIME,
    deadline DATETIME,
    FOREIGN KEY (company_id) REFERENCES companies(id)
);

-- Create professional_skills table
CREATE TABLE professional_skills (
    professional_id BIGINT NOT NULL,
    skill_id BIGINT NOT NULL,
    PRIMARY KEY (professional_id, skill_id),
    FOREIGN KEY (professional_id) REFERENCES professionals(id),
    FOREIGN KEY (skill_id) REFERENCES skills(id)
);

-- Create opportunity_skills table
CREATE TABLE opportunity_skills (
    opportunity_id BIGINT NOT NULL,
    skill_id BIGINT NOT NULL,
    PRIMARY KEY (opportunity_id, skill_id),
    FOREIGN KEY (opportunity_id) REFERENCES opportunities(id),
    FOREIGN KEY (skill_id) REFERENCES skills(id)
);
