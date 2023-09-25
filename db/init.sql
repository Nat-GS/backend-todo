-- Created by Vertabelo (http://vertabelo.com)
-- Last modification date: 2023-09-25 22:36:22.01

-- tables
-- Table: auth
CREATE TABLE auth (
    id_auth int  NOT NULL,
    id_user int  NOT NULL,
    username int  NOT NULL,
    password int  NOT NULL,
    CONSTRAINT auth_pk PRIMARY KEY (id_auth)
);

-- Table: label
CREATE TABLE label (
    id_label int  NOT NULL,
    label_name int  NOT NULL,
    label_color int  NOT NULL,
    CONSTRAINT label_pk PRIMARY KEY (id_label)
);

-- Table: task
CREATE TABLE task (
    id_task int  NOT NULL,
    id_user int  NOT NULL,
    creation_date int  NOT NULL,
    finish_date int  NOT NULL,
    execution_date int  NOT NULL,
    description int  NOT NULL,
    state int  NOT NULL,
    CONSTRAINT task_pk PRIMARY KEY (id_task)
);

-- Table: task_label
CREATE TABLE task_label (
    id_task int  NOT NULL,
    id_label int  NOT NULL
);

-- Table: user
CREATE TABLE "user" (
    id_user int  NOT NULL,
    name int  NOT NULL,
    gmail int  NOT NULL,
    CONSTRAINT user_pk PRIMARY KEY (id_user)
);

-- foreign keys
-- Reference: auth_user (table: auth)
ALTER TABLE auth ADD CONSTRAINT auth_user
    FOREIGN KEY (id_user)
    REFERENCES "user" (id_user)  
    NOT DEFERRABLE 
    INITIALLY IMMEDIATE
;

-- Reference: task_label_label (table: task_label)
ALTER TABLE task_label ADD CONSTRAINT task_label_label
    FOREIGN KEY (id_label)
    REFERENCES label (id_label)  
    NOT DEFERRABLE 
    INITIALLY IMMEDIATE
;

-- Reference: task_label_task (table: task_label)
ALTER TABLE task_label ADD CONSTRAINT task_label_task
    FOREIGN KEY (id_task)
    REFERENCES task (id_task)  
    NOT DEFERRABLE 
    INITIALLY IMMEDIATE
;

-- Reference: task_user (table: task)
ALTER TABLE task ADD CONSTRAINT task_user
    FOREIGN KEY (id_user)
    REFERENCES "user" (id_user)  
    NOT DEFERRABLE 
    INITIALLY IMMEDIATE
;

-- End of file.
