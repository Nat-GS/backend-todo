package todo.bo.edu.ucb.backendtodolist.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import todo.bo.edu.ucb.backendtodolist.bl.LabelBl;
import todo.bo.edu.ucb.backendtodolist.dto.LabelDto;

import java.util.*;

@RestController
@RequestMapping ("/api/v1/label/")
public class LabelApi {
    @Autowired
    private LabelBl labelBl;

    @GetMapping
    private ResponseEntity<List<LabelDto>> getAllLabel(){
        return ResponseEntity.ok(labelBl.findAll());
    }


}
