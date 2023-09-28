package todo.bo.edu.ucb.backendtodolist.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import todo.bo.edu.ucb.backendtodolist.bl.AuthBl;
import todo.bo.edu.ucb.backendtodolist.dto.AuthDto;

import java.util.List;

@RestController
@RequestMapping("/api/v1/auth/")
public class AuthApi {
    @Autowired
    private AuthBl authBl;

    @GetMapping
    private ResponseEntity<List<AuthDto>> getAllLabel(){
        return ResponseEntity.ok(authBl.findAll());
    }
}
