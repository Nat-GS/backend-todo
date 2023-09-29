package todo.bo.edu.ucb.backendtodolist.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import todo.bo.edu.ucb.backendtodolist.dto.UserinfoDto;

public interface UserinfoDao extends JpaRepository<UserinfoDto, Integer> {
}
