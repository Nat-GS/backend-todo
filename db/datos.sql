insert into userinfo(name,gmail) values
('Juan Perez','jperez@gmail.com'),
('Selena Quintanilla','squintanilla@gmail.com');

insert into auth(id_user,username,password) values
(1,'jperez','1234'),
(2,'selena123','1180');

insert into task(id_user,creation_date,finish_date,execution_date,title,description,state)
values (1,timestamp ,'2023-09-28',null,'limpiar casa','se debe limpiar la cocina y el dormitorio',false);