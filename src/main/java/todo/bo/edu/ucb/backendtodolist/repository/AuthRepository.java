package todo.bo.edu.ucb.backendtodolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import todo.bo.edu.ucb.backendtodolist.dto.AuthDto;

public interface AuthRepository extends JpaRepository<AuthDto, Integer> {
}
