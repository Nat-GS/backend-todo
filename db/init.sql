-- Created by Vertabelo (http://vertabelo.com)
-- Last modification date: 2023-09-27 18:53:06.446

-- tables
-- Table: auth
CREATE TABLE auth (
                      id_auth serial  NOT NULL,
                      id_userinfo int  NOT NULL,
                      username varchar(20)  NOT NULL,
                      password varchar(12)  NOT NULL,
                      CONSTRAINT auth_pk PRIMARY KEY (id_auth)
);

-- Table: label
CREATE TABLE label (
                       id_label serial  NOT NULL,
                       label_name varchar(25)  NOT NULL,
                       label_color varchar(10)  NOT NULL,
                       id_userinfo int  NOT NULL,
                       CONSTRAINT label_pk PRIMARY KEY (id_label)
);

-- Table: task
CREATE TABLE task (
                      id_task serial  NOT NULL,
                      id_userinfo int  NOT NULL,
                      creation_date timestamp  NOT NULL,
                      finish_date date  NOT NULL,
                      execution_date timestamp  NULL,
                      title varchar(40)  NOT NULL,
                      description varchar(200)  NOT NULL,
                      state boolean  NOT NULL,
                      label_id_label int  NOT NULL,
                      CONSTRAINT task_pk PRIMARY KEY (id_task)
);

-- Table: userinfo
CREATE TABLE userinfo (
                          id_userinfo serial  NOT NULL,
                          name varchar(50)  NOT NULL,
                          gmail varchar(50)  NOT NULL,
                          CONSTRAINT userinfo_pk PRIMARY KEY (id_userinfo)
);

-- foreign keys
-- Reference: auth_user (table: auth)
ALTER TABLE auth ADD CONSTRAINT auth_user
    FOREIGN KEY (id_userinfo)
        REFERENCES userinfo (id_userinfo)
        NOT DEFERRABLE
            INITIALLY IMMEDIATE
;

-- Reference: label_user (table: label)
ALTER TABLE label ADD CONSTRAINT label_user
    FOREIGN KEY (id_userinfo)
        REFERENCES userinfo (id_userinfo)
        NOT DEFERRABLE
            INITIALLY IMMEDIATE
;

-- Reference: task_label (table: task)
ALTER TABLE task ADD CONSTRAINT task_label
    FOREIGN KEY (label_id_label)
        REFERENCES label (id_label)
        NOT DEFERRABLE
            INITIALLY IMMEDIATE
;

-- Reference: task_user (table: task)
ALTER TABLE task ADD CONSTRAINT task_user
    FOREIGN KEY (id_userinfo)
        REFERENCES userinfo (id_userinfo)
        NOT DEFERRABLE
            INITIALLY IMMEDIATE
;

-- End of file.
