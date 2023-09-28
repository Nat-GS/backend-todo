# backend-todo
Este es un repositorio con el backend para un todo list

### Base de datos
Para hacer funcionar la base de datos:
1. Descargar el postgres para docker
```
sudo docker pull postgres:15.4
```
2. Crear la imagen en docker y la base de datos:
```
sudo docker run --name postgres-todo -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=1234 -e POSTGRES_DB=todo_list -d -p 5433:5432 postgres
```
3. Ejecutar la base de datos en la imagen creada
```
sudo docker exec -it postgres-todo psql -U postgres -d todo_list
```
4. Copiar el contenido de la carpeta db/init.sql
5. Para borrar el contenedor
```
sudo docker stop postgres-todo
```
```
sudo docker rm postgres-todo
```