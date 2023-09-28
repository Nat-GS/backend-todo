package todo.bo.edu.ucb.backendtodolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import todo.bo.edu.ucb.backendtodolist.dto.UserinfoDto;

public interface UserinfoRepository extends JpaRepository<UserinfoDto, Integer> {
}
