package todo.bo.edu.ucb.backendtodolist.bl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Service;
import todo.bo.edu.ucb.backendtodolist.dao.UserinfoDao;
import todo.bo.edu.ucb.backendtodolist.dto.LabelDto;
import todo.bo.edu.ucb.backendtodolist.dto.UserinfoDto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@Service
public class UserinfoBl implements UserinfoDao {
    @Autowired
    private UserinfoDao userinfoDao;

    @Override
    public void flush() {

    }

    @Override
    public <S extends UserinfoDto> S saveAndFlush(S entity) {
        return userinfoDao.saveAndFlush(entity);
    }

    @Override
    public <S extends UserinfoDto> List<S> saveAllAndFlush(Iterable<S> entities) {
        return null;
    }

    @Override
    public void deleteInBatch(Iterable<UserinfoDto> entities) {
        UserinfoDao.super.deleteInBatch(entities);
    }

    @Override
    public void deleteAllInBatch(Iterable<UserinfoDto> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Integer> integers) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public UserinfoDto getOne(Integer integer) {
        return null;
    }

    @Override
    public UserinfoDto getById(Integer integer) {
        return null;
    }

    public List<UserinfoDto>  getUserById(long id) {
        List<UserinfoDto> userAnswer = new ArrayList<>();
        List<UserinfoDto> user = userinfoDao.findAll();
        for (int i=0; i<user.size(); i++){
            if(user.get(i).getId_userinfo()==id){
                userAnswer.add(user.get(i));
            }
        }
        return userAnswer;
    }

    @Override
    public UserinfoDto getReferenceById(Integer integer) {
        return null;
    }

    @Override
    public <S extends UserinfoDto> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends UserinfoDto> List<S> findAll(Example<S> example) {
        return null;
    }

    @Override
    public <S extends UserinfoDto> List<S> findAll(Example<S> example, Sort sort) {
        return null;
    }

    @Override
    public <S extends UserinfoDto> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends UserinfoDto> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends UserinfoDto> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends UserinfoDto, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public <S extends UserinfoDto> S save(S entity) {
        return null;
    }

    @Override
    public <S extends UserinfoDto> List<S> saveAll(Iterable<S> entities) {
        return null;
    }

    @Override
    public Optional<UserinfoDto> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(Integer integer) {
        return false;
    }

    @Override
    public List<UserinfoDto> findAll() {
        return userinfoDao.findAll();
    }

    @Override
    public List<UserinfoDto> findAllById(Iterable<Integer> integers) {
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
    public void delete(UserinfoDto entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Integer> integers) {

    }

    @Override
    public void deleteAll(Iterable<? extends UserinfoDto> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<UserinfoDto> findAll(Sort sort) {
        return null;
    }

    @Override
    public Page<UserinfoDto> findAll(Pageable pageable) {
        return null;
    }
}
