package todo.bo.edu.ucb.backendtodolist.bl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Service;
import todo.bo.edu.ucb.backendtodolist.dao.AuthDao;
import todo.bo.edu.ucb.backendtodolist.dto.AuthDto;
import todo.bo.edu.ucb.backendtodolist.dto.UserinfoDto;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@Service
public class AuthBl implements AuthDao {
    @Autowired
    private AuthDao authDao;
    private static final Logger log = LoggerFactory.getLogger(TaskBl.class);

    @Override
    public void flush() {

    }
    public Integer authenticateUser(String username, String password) {
        // Buscar el AuthDto correspondiente al username
        AuthDto authDto = authDao.findByUsername(username);

        if (authDto != null && authDto.getPassword().equals(password)) {
            log.info("Autenticación exitosa");
            return authDto.getUserinfoDto().getId_userinfo();
        } else {
            log.warn("Autenticación fallida");
            return -1;
        }
    }

    public List<AuthDto> findAll() {
        return authDao.findAll();
    }

    public AuthDto createUser(AuthDto newUser) {
        return authDao.save(newUser);
    }


    @Override
    public <S extends AuthDto> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends AuthDto> List<S> saveAllAndFlush(Iterable<S> entities) {
        return null;
    }

    @Override
    public void deleteAllInBatch(Iterable<AuthDto> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Integer> integers) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public AuthDto getOne(Integer integer) {
        return null;
    }

    @Override
    public AuthDto getById(Integer integer) {
        return null;
    }

    @Override
    public AuthDto getReferenceById(Integer integer) {
        return null;
    }

    @Override
    public <S extends AuthDto> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends AuthDto> List<S> findAll(Example<S> example) {
        return null;
    }

    @Override
    public <S extends AuthDto> List<S> findAll(Example<S> example, Sort sort) {
        return null;
    }

    @Override
    public <S extends AuthDto> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends AuthDto> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends AuthDto> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends AuthDto, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public <S extends AuthDto> S save(S entity) {
        return null;
    }

    @Override
    public <S extends AuthDto> List<S> saveAll(Iterable<S> entities) {
        return null;
    }

    @Override
    public Optional<AuthDto> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(Integer integer) {
        return false;
    }


    @Override
    public List<AuthDto> findAllById(Iterable<Integer> integers) {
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
    public void delete(AuthDto entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Integer> integers) {

    }

    @Override
    public void deleteAll(Iterable<? extends AuthDto> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<AuthDto> findAll(Sort sort) {
        return null;
    }

    @Override
    public Page<AuthDto> findAll(Pageable pageable) {
        return null;
    }

    @Override
    public AuthDto findByUsername(String username) {
        return null;
    }
}
