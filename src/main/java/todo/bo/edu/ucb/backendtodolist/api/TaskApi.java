package todo.bo.edu.ucb.backendtodolist.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import todo.bo.edu.ucb.backendtodolist.bl.TaskBl;
import todo.bo.edu.ucb.backendtodolist.dto.LabelDto;
import todo.bo.edu.ucb.backendtodolist.dto.TaskDto;

import java.net.URI;
import java.util.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/v1/")
public class TaskApi {
    @Autowired
    private TaskBl taskBl;
    private static final Logger log = LoggerFactory.getLogger(TaskApi.class);

    @GetMapping("task/")
    public ResponseEntity<List<TaskDto>> getAllTask(){
        log.info("Se devuelve una lista de tasks");
        return ResponseEntity.ok(taskBl.findAll());
    }
    @GetMapping("user/{id}/task/")
    private ResponseEntity<List<TaskDto>> getTaskByUserId(@PathVariable("id") int idUser){
        try {
            log.info("Se devolvera una lista de tasks segun id del user");
            if(taskBl.findAllTaskByUserinfo(idUser).size()==0){
                log.warn("No hay datos en la tabla task");
                return null;
            }
            return ResponseEntity.ok(taskBl.findAllTaskByUserinfo(idUser));
        }catch (Exception e){
            log.error("Error"+e);
        }
        log.info("No se encontro ningun registro");
        return null;
    }

    @PostMapping
    public ResponseEntity<TaskDto> saveNewLabel(@RequestBody TaskDto taskDto){ //Ingresar nuevo task
        try {
            TaskDto tasksaved = taskBl.create(taskDto);
            return ResponseEntity.created(new URI("/api/v1/task/" + tasksaved.getId_task())).body(tasksaved);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("task/{id}")
    public ResponseEntity<Void> updateLabel(
            @PathVariable("id") int id,
            @RequestBody TaskDto updatedTask) {
        try {
            log.info("Invocando a la funcion update del task");
            taskBl.updateState(id, updatedTask.getState());
            log.info("Actualizacion en orden");
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            log.error("Error: "+e);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}
