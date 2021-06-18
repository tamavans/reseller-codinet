package es.gossan.telefonia.mm.reseller.app.services.security;

import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.security.User;
import es.gossan.telefonia.mm.reseller.app.repositories.security.UserRepository;

@Service("userService")
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private MessagesUtils messagesUtils;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserRepository userRepository;

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> findById(String userId) {
        return userRepository.findById(userId);
    }

    @Override
    public Optional<User> findByUserNameAndPasswd(String username, String password) {
        List<User> foundUsers = userRepository.findAll(Example.of(User.builder().username(username).password(password).enabled(true).build()));
        if (foundUsers != null && foundUsers.size() == 1) {
            return Optional.of(foundUsers.get(0));
        }
        return Optional.empty();
    }

    private void validateUser(User user) throws RuleException {
        if (user == null) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.USER_RULE_EMPTY));
        }

        if (StringUtils.isBlank(user.getUsername())) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.USER_RULE_USERNAME_EMPTY));
        }
        if (user.getUsername().length() > UserService.MAX_USER_NAME) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.USER_RULE_USERNAME_SIZE, UserService.MAX_USER_NAME));
        }

        if (StringUtils.isBlank(user.getId()) && StringUtils.isBlank(user.getPassword())) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.USER_RULE_PASSWORD_EMPTY));
        }
        if (StringUtils.isBlank(user.getId()) && user.getPassword().length() > UserService.MAX_PASSWD) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.USER_RULE_PASSWORD_SIZE, UserService.MAX_PASSWD));
        }

        if (user.getDomain() == null || StringUtils.isBlank(user.getDomain().getId())) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.USER_RULE_DOMAIN_EMPTY));
        }

        if (user.getAuths() == null || user.getAuths().isEmpty()) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.USER_RULE_AUTH_EMPTY));
        }
    }

    private void setUp(User user) {
        if (StringUtils.isBlank(user.getId())) {
            user.setId(null);
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        } else {
            Optional<User> original = userRepository.findById(user.getId());

            if (original.isPresent()) {
                if (StringUtils.isBlank(user.getPassword())) {
                    user.setPassword(original.get().getPassword());
                } else {
                    user.setPassword(passwordEncoder.encode(user.getPassword()));
                }
            } else {
                throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
            }
        }
    }

    @Override
    public User save(User user) {
        validateUser(user);
        setUp(user);
        return userRepository.save(user);
    }

    @Override
    public void delete(String userId) {
        userRepository.deleteById(userId);
    }

}
