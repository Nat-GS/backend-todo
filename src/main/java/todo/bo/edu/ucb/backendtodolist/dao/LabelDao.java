package todo.bo.edu.ucb.backendtodolist.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import todo.bo.edu.ucb.backendtodolist.dto.LabelDto;

public interface LabelDao extends JpaRepository<LabelDto, Integer> {
}
