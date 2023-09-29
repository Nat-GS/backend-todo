insert into userinfo(id_userinfo,name,gmail) values
(1,'Juan Perez','jperez@gmail.com'),
(2,'Selena Quintanilla','squintanilla@gmail.com');

insert into auth(id_user,username,password) values
(1,'jperez','1234'),
(2,'selena123','1180');

insert into label(id_label,label_name,label_color,id_userinfo)
values(1,'casa','verde',1);

insert into task(id_task,id_userinfo,creation_date,finish_date,execution_date,title,description,state,id_label)
values (1,1,'2023-09-20 13:00:00','2023-10-5',null,'limpiar casa','se debe limpiar la cocina y el dormitorio',false,1);
