package todo.bo.edu.ucb.backendtodolist.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import todo.bo.edu.ucb.backendtodolist.bl.AuthBl;
import todo.bo.edu.ucb.backendtodolist.dto.AuthDto;

import java.util.List;

@RestController
@RequestMapping("/api/v1/auth/")
public class AuthApi {
    @Autowired
    private AuthBl authBl;

    @GetMapping
    private ResponseEntity<List<AuthDto>> getAllAuth(){
        return ResponseEntity.ok(authBl.findAll());
    }

    @PostMapping
    public ResponseEntity<String> authenticate(@RequestBody AuthDto authDto) {
        String username = authDto.getUsername();
        String password = authDto.getPassword();
        boolean isAuthenticated = authBl.authenticateUser(username, password);
        if (isAuthenticated) {
            return ResponseEntity.ok("Authentication successful");
        } else {
            return ResponseEntity.status(401).body("Authentication failed");
        }
    }
}
