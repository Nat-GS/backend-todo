package todo.bo.edu.ucb.backendtodolist.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import todo.bo.edu.ucb.backendtodolist.bl.UserinfoBl;
import todo.bo.edu.ucb.backendtodolist.dto.UserinfoDto;

import java.util.List;

@RestController
@RequestMapping("/api/v1/")
public class UserinfoApi {
    @Autowired
    private UserinfoBl userinfoBl;

    @GetMapping("user/")
    private ResponseEntity<List<UserinfoDto>> getAllUser(){
        return ResponseEntity.ok(userinfoBl.findAll());
    }

    @GetMapping("user/{id}/")
    private ResponseEntity<List<UserinfoDto>> getUserById(@PathVariable("id") long iduserinfo){
        return ResponseEntity.ok(userinfoBl.getUserById(iduserinfo));
    }

}
