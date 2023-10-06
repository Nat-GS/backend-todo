insert into userinfo(id_userinfo,name,gmail) values
(1,'Juan Perez','jperez@gmail.com'),
(2,'Selena Quintanilla','squintanilla@gmail.com');

insert into auth(id_auth,id_userinfo,username,password) values
(1,1,'jperez','1234'),
(2,2,'selena123','1180');

insert into label(id_label,label_name,label_color,id_userinfo)
values(1,'casa','verde',1),
      (2,'trabajo','azul',1),
      (3,'casa','morado',2);

insert into task()
