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

@RestController
@RequestMapping("/api/v1/")
public class TaskApi {
    @Autowired
    private TaskBl taskBl;

    @GetMapping("task/")
    private ResponseEntity<List<TaskDto>> getAllTask(){
        return ResponseEntity.ok(taskBl.findAll());
    }

    @PostMapping("task/")
    public ResponseEntity<TaskDto> saveNewLabel(@RequestBody TaskDto taskDto){ //Ingresar nuevo task
        try {
            TaskDto tasksaved = taskBl.create(taskDto);
            return ResponseEntity.created(new URI("/api/v1/task/" + tasksaved.getId_task())).body(tasksaved);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

}
