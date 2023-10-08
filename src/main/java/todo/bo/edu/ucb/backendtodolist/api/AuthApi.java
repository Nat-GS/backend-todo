package todo.bo.edu.ucb.backendtodolist.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    private static final Logger log = LoggerFactory.getLogger(TaskApi.class);

    @GetMapping
    private ResponseEntity<List<AuthDto>> getAllAuth(){
        return ResponseEntity.ok(authBl.findAll());
    }

    @PostMapping
    public ResponseEntity<Integer> authenticate(@RequestBody AuthDto authDto) {
        String username = authDto.getUsername();
        String password = authDto.getPassword();
        int isAuthenticated = authBl.authenticateUser(username, password);
        if (isAuthenticated != -1) {
            log.info("Authentication successful");
            return ResponseEntity.ok(isAuthenticated);
        } else {
            log.warn("Authentication failed");
            return ResponseEntity.status(401).body(-1);
        }
    }
}
