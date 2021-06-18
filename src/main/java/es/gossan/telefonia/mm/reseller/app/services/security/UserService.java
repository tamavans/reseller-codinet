package es.gossan.telefonia.mm.reseller.app.services.security;

import java.util.List;
import java.util.Optional;

import es.gossan.telefonia.mm.reseller.app.documents.security.User;

public interface UserService {

    static final int MAX_USER_NAME = 20;
    static final int MAX_PASSWD = 20;

    // reads
    List<User> findAll();

    Optional<User> findById(String userId);

    Optional<User> findByUserNameAndPasswd(String username, String password);

    // writes
    User save(User user);

    void delete(String userId);

}
