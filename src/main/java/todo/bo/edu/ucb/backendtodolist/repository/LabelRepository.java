package todo.bo.edu.ucb.backendtodolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import todo.bo.edu.ucb.backendtodolist.dto.LabelDto;

public interface LabelRepository extends JpaRepository<LabelDto, Integer> {
}
