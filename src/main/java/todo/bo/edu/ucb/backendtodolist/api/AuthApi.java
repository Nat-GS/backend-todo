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
@RequestMapping("/api/v1/")
public class AuthApi {
    @Autowired
    private AuthBl authBl;

    @GetMapping("auth/")
    private ResponseEntity<List<AuthDto>> getAllAuth(){
        return ResponseEntity.ok(authBl.findAll());
    }
    @GetMapping("auth/{user}")//hash? pide usuario? pide contraseña?
    private ResponseEntity<List<AuthDto>> getAuthById(){
        return ResponseEntity.ok(authBl.findAll());
    }
}
