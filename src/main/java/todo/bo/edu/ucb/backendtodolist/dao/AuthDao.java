package todo.bo.edu.ucb.backendtodolist.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import todo.bo.edu.ucb.backendtodolist.dto.AuthDto;

public interface AuthDao extends JpaRepository<AuthDto, Integer> {
    AuthDto findByUsername(String username);
}
