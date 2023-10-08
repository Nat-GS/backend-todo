package todo.bo.edu.ucb.backendtodolist.bl;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Service;
import todo.bo.edu.ucb.backendtodolist.dao.TaskDao;
import todo.bo.edu.ucb.backendtodolist.dto.TaskDto;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class TaskBl implements TaskDao {
    @Autowired
    private TaskDao taskDao;
    private static final Logger log = LoggerFactory.getLogger(TaskBl.class);

    @Override
    public void flush() {

    }
    public List<TaskDto> getAllTasks() {
        log.info("Se esta buscando tasks");
        return taskDao.findAll();
    }

    @Override
    public List<TaskDto> findAll() {
        log.info("Se está buscando tasks");
        List<TaskDto> tasks = taskDao.findAll();

        // Formatea la fecha en cada TaskDto
        for (TaskDto taskDto : tasks) {
            Date executionDate = taskDto.getExecution_date();
            String formattedExecutionDate = formatDate(executionDate);

            // Convierte la fecha formateada de String a Date
            try {
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                executionDate = dateFormat.parse(formattedExecutionDate);
                taskDto.setExecution_date(executionDate); // Almacena la fecha formateada
            } catch (ParseException e) {
                log.error("Error al convertir la fecha: " + e.getMessage());
            }
        }

        return tasks;
    }

    // Método para formatear la fecha
    private String formatDate(Date date) {
        // Formatea la fecha y hora según tu preferencia (por ejemplo, "yyyy-MM-dd HH:mm:ss")
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return dateFormat.format(date);
    }


    public void updateState(Integer id, Boolean state) {
        log.info("Buscando si el valor está presente");
        Optional<TaskDto> taskOptional = taskDao.findById(id);
        if (taskOptional.isPresent()) {
            log.info("Valor presente");
            TaskDto taskDto = taskOptional.get();
            if (taskDto.getState() != state) {
                log.warn("Se está cambiando el estado del task");
                taskDto.setState(state);

                if (state) {
                    Date executionDate = new Date();
                    taskDto.setExecution_date(executionDate);
                }
            }
            taskDao.save(taskDto);
        } else {
            throw new EntityNotFoundException("No se encontró ningún task con el ID proporcionado: " + id);
        }
    }

    @Override
    public <S extends TaskDto> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends TaskDto> List<S> saveAllAndFlush(Iterable<S> entities) {
        return null;
    }

    @Override
    public void deleteAllInBatch(Iterable<TaskDto> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Integer> integers) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public TaskDto getOne(Integer integer) {
        return null;
    }

    @Override
    public TaskDto getById(Integer integer) {
        return null;
    }

    @Override
    public TaskDto getReferenceById(Integer integer) {
        return null;
    }

    @Override
    public <S extends TaskDto> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends TaskDto> List<S> findAll(Example<S> example) {
        return null;
    }

    @Override
    public <S extends TaskDto> List<S> findAll(Example<S> example, Sort sort) {
        return null;
    }

    @Override
    public <S extends TaskDto> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends TaskDto> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends TaskDto> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends TaskDto, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public <S extends TaskDto> S save(S entity) {
        return null;
    }

    @Override
    public <S extends TaskDto> List<S> saveAll(Iterable<S> entities) {
        return null;
    }

    @Override
    public Optional<TaskDto> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(Integer integer) {
        return false;
    }

    @Override
    public List<TaskDto> findAllById(Iterable<Integer> integers) {
        return null;
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Integer integer) {

    }

    @Override
    public void delete(TaskDto entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Integer> integers) {

    }

    @Override
    public void deleteAll(Iterable<? extends TaskDto> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<TaskDto> findAll(Sort sort) {
        return null;
    }

    @Override
    public Page<TaskDto> findAll(Pageable pageable) {
        return null;
    }

    public List<TaskDto> findAllTaskByUserinfo(long id) {
        log.info("Se esta creando la lista de datos");
        return taskDao.findAll().stream()
                .filter(task -> task.getUserinfoDto().getId_userinfo() == id)
                .collect(Collectors.toList());
    }

    public TaskDto create(TaskDto taskDto) {
        try {
            log.info("se esta creando la tarea");
            return taskDao.save(taskDto);
        } catch (Exception e) {
            // Log the exception for debugging purposes
            e.printStackTrace();
            log.error("Error: "+e);
            throw new RuntimeException("Failed to create task.");
        }
    }

}