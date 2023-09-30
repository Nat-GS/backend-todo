package todo.bo.edu.ucb.backendtodolist.bl;

import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Service;
import todo.bo.edu.ucb.backendtodolist.dto.LabelDto;
import todo.bo.edu.ucb.backendtodolist.dao.LabelDao;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;


@Service
public class LabelBl implements LabelDao {
    @Autowired
    private LabelDao labelDao;
    private static final Logger log = LoggerFactory.getLogger(TaskBl.class);

    @Override
    public void flush() {

    }
    @Override
    public List<LabelDto> findAll() {
        return labelDao.findAll();
    }

    public List<LabelDto> findAllByUserinfo(long id){
        List<LabelDto> labelAnswer = new ArrayList<>();
        List<LabelDto> label = labelDao.findAll();
        for (int i=0; i<label.size(); i++){
            if(label.get(i).getUserinfoDto().getId_userinfo()==id){
                labelAnswer.add(label.get(i));
            }
        }
        return labelAnswer;
    }

    public void updateLabel(Integer id, String newName, String newColor) {
        log.info("Buscando si el valor esta presente");
        Optional<LabelDto> labelOptional = labelDao.findById(id);
        if (labelOptional.isPresent()) {
            log.info("Valor presente");
            LabelDto labelDto = labelOptional.get();
            if (newName != null) {
                log.warn("Se esta cambiando el nombre");
                labelDto.setLabel_name(newName);
            }
            if (newColor != null) {
                log.warn("Se esta cambiando el color");
                labelDto.setLabel_color(newColor);
            }
            labelDao.save(labelDto);
        } else {
            throw new EntityNotFoundException("No se encontró ninguna etiqueta con el ID proporcionado: " + id);
        }
    }
    @Override
    public <S extends LabelDto> S saveAndFlush(S entity) {
        return labelDao.saveAndFlush(entity);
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
        return labelDao.save(entity);
    }

    public boolean create (LabelDto labelDto){
        log.info("funcion de guardado de datos");
        labelDto = labelDao.save(labelDto);
        return labelDto != null;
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
    public List<LabelDto> findAllById(Iterable<Integer> integers) {
        return null;
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Integer id) {
        System.out.println("Deleting label with ID: " + id);

        try {
            labelDao.deleteById(id);
            System.out.println("Label deleted successfully.");
        } catch (EmptyResultDataAccessException e) {
            throw new EntityNotFoundException("No se encontró ninguna etiqueta con el ID proporcionado: " + id);
        }
    }


    @Override
    public void delete(LabelDto entity) {
        labelDao.delete(entity);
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
