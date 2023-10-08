package todo.bo.edu.ucb.backendtodolist.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import todo.bo.edu.ucb.backendtodolist.bl.TaskBl;
import todo.bo.edu.ucb.backendtodolist.dto.TaskDto;

import java.net.URI;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/v1/")
public class TaskApi {
    @Autowired
    private TaskBl taskBl;
    private static final Logger log = LoggerFactory.getLogger(TaskApi.class);

    @GetMapping("task/")
    public List<TaskDto> getAllTasks() {
        return taskBl.getAllTasks();
    }

    @GetMapping("/user/{id}/task/")  // Modified the endpoint for better clarity
    public ResponseEntity<List<TaskDto>> getTaskByUserId(@PathVariable("id") int idUser) {
        try {
            log.info("Se devolvera una lista de tasks segun id del user");
            List<TaskDto> tasks = taskBl.findAllTaskByUserinfo(idUser);
            if (tasks.isEmpty()) {
                log.warn("No hay datos en la tabla task");
                return ResponseEntity.status(HttpStatus.NO_CONTENT).body(tasks);
            }
            return ResponseEntity.ok(tasks);
        } catch (Exception e) {
            log.error("Error: " + e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("task/")
    public ResponseEntity<TaskDto> saveNewTask(@RequestBody TaskDto taskDto) {
        try {
            taskDto.setCreation_date(new Date());
            log.info("Agregando tarea con timestamp");
            TaskDto taskSaved = taskBl.create(taskDto);
            return ResponseEntity.created(new URI("/api/v1/task/" + taskSaved.getId_task())).body(taskSaved);
        } catch (Exception e) {
            return ResponseEntity.status(400).build();
        }
    }

    @PutMapping("task/{id}/")
    public ResponseEntity<Void> updateTask(@PathVariable("id") int id, @RequestBody TaskDto updatedTask) {
        try {
            log.info("Invocando a la funcion update del task");
            taskBl.updateState(id, updatedTask.getState());
            log.info("Actualizacion en orden");
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            log.error("Error: " + e);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
