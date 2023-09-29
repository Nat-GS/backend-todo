package todo.bo.edu.ucb.backendtodolist.bl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Service;
import todo.bo.edu.ucb.backendtodolist.dao.TaskDao;
import todo.bo.edu.ucb.backendtodolist.dto.LabelDto;
import todo.bo.edu.ucb.backendtodolist.dto.TaskDto;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@Service
public class TaskBl implements TaskDao {
    @Autowired
    private TaskDao taskDao;

    @Override
    public void flush() {

    }

    public TaskDto create (TaskDto taskDto){
        return taskDao.save(taskDto);
    }

    @Override
    public <S extends TaskDto> S saveAndFlush(S entity) {
        return taskDao.saveAndFlush(entity);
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
        return taskDao.findAll(example);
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
        return taskDao.save(entity);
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
    public List<TaskDto> findAll() {
        return taskDao.findAll();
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
}
