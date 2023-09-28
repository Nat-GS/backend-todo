package todo.bo.edu.ucb.backendtodolist.bl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Service;
import todo.bo.edu.ucb.backendtodolist.dto.LabelDto;
import todo.bo.edu.ucb.backendtodolist.repository.LabelRepository;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@Service
public class LabelBl implements LabelRepository {
    @Autowired
    private LabelRepository labelRepository;

    @Override
    public void flush() {

    }

    @Override
    public <S extends LabelDto> S saveAndFlush(S entity) {
        return labelRepository.saveAndFlush(entity);
    }

    @Override
    public <S extends LabelDto> List<S> saveAllAndFlush(Iterable<S> entities) {
        return null;
    }

    @Override
    public void deleteAllInBatch(Iterable<LabelDto> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Integer> integers) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public LabelDto getOne(Integer integer) {
        return null;
    }

    @Override
    public LabelDto getById(Integer integer) {
        return null;
    }

    @Override
    public LabelDto getReferenceById(Integer integer) {
        return null;
    }

    @Override
    public <S extends LabelDto> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends LabelDto> List<S> findAll(Example<S> example) {
        return null;
    }

    @Override
    public <S extends LabelDto> List<S> findAll(Example<S> example, Sort sort) {
        return null;
    }

    @Override
    public <S extends LabelDto> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends LabelDto> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends LabelDto> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends LabelDto, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public <S extends LabelDto> S save(S entity) {
        return labelRepository.save(entity);
    }

    @Override
    public <S extends LabelDto> List<S> saveAll(Iterable<S> entities) {
        return null;
    }

    @Override
    public Optional<LabelDto> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(Integer integer) {
        return false;
    }

    @Override
    public List<LabelDto> findAll() {
        return labelRepository.findAll();
    }

    @Override
    public List<LabelDto> findAllById(Iterable<Integer> integers) {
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
    public void delete(LabelDto entity) {
        labelRepository.delete(entity);
    }

    @Override
    public void deleteAllById(Iterable<? extends Integer> integers) {

    }

    @Override
    public void deleteAll(Iterable<? extends LabelDto> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<LabelDto> findAll(Sort sort) {
        return null;
    }

    @Override
    public Page<LabelDto> findAll(Pageable pageable) {
        return null;
    }
}
