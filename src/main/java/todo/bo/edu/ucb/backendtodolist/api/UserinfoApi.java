package todo.bo.edu.ucb.backendtodolist.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import todo.bo.edu.ucb.backendtodolist.bl.UserinfoBl;
import todo.bo.edu.ucb.backendtodolist.dto.UserinfoDto;

import java.util.List;

@RestController
@RequestMapping("/api/v1/userinfo/")
public class UserinfoApi {
    @Autowired
    private UserinfoBl userinfoBl;

    @GetMapping
    private ResponseEntity<List<UserinfoDto>> getAllLabel(){
        return ResponseEntity.ok(userinfoBl.findAll());
    }
}
