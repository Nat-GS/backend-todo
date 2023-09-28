package todo.bo.edu.ucb.backendtodolist.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import todo.bo.edu.ucb.backendtodolist.bl.TaskBl;
import todo.bo.edu.ucb.backendtodolist.dto.TaskDto;

import java.util.*;

@RestController
@RequestMapping("/api/v1/task/")
public class TaskApi {
    @Autowired
    private TaskBl taskBl;

    @GetMapping
    private ResponseEntity<List<TaskDto>> getAllTask(){
        return ResponseEntity.ok(taskBl.findAll());
    }
    
}
