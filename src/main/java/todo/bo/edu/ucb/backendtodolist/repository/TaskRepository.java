package todo.bo.edu.ucb.backendtodolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import todo.bo.edu.ucb.backendtodolist.dto.TaskDto;

public interface TaskRepository extends JpaRepository<TaskDto, Integer> {
}
