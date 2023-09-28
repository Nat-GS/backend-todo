insert into userinfo(id_userinfo,name,gmail) values
(1,'Juan Perez','jperez@gmail.com'),
(2,'Selena Quintanilla','squintanilla@gmail.com');

insert into auth(id_user,username,password) values
(1,'jperez','1234'),
(2,'selena123','1180');

insert into task(id_user,creation_date,finish_date,execution_date,title,description,state)
values (1,timestamp ,'2023-09-28',null,'limpiar casa','se debe limpiar la cocina y el dormitorio',false);


insert into label(id_label,label_name,label_color,id_userinfo)
values(1,'casa','verde',1);
