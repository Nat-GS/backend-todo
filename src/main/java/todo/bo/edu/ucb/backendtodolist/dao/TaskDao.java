package todo.bo.edu.ucb.backendtodolist.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import todo.bo.edu.ucb.backendtodolist.dto.TaskDto;

public interface TaskDao extends JpaRepository<TaskDto, Integer> {
}
