package es.gossan.telefonia.mm.reseller.app.services.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.security.config.BeanIds;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.gossan.telefonia.mm.reseller.app.documents.security.User;
import es.gossan.telefonia.mm.reseller.app.dto.security.GossanUserDetails;
import es.gossan.telefonia.mm.reseller.app.repositories.security.UserRepository;

@Service(BeanIds.USER_DETAILS_SERVICE)
@Transactional
public class UserDetailServiceResellerImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user = userRepository.findOne(Example.of(User.builder().username(username).enabled(true).build()));
        if (user.isPresent()) {
            return GossanUserDetails.builder()

                    .username(user.get().getUsername())

                    .password(user.get().getPassword())

                    .authorities(AuthorityUtils.createAuthorityList(user.get().getAuths().toArray(new String[user.get().getAuths().size()])))

                    .enabled(Boolean.TRUE.equals(user.get().getEnabled()))

                    .accountNonExpired(true)

                    .accountNonLocked(true)

                    .credentialsNonExpired(true)

                    .domain(user.get().getDomain())

                    .build();
        }
        //
        // return GossanUserDetails.builder()
        //
        // .username(username)
        //
        // .password("$2a$10$Jhzb31h5F/AOTHQhAMoo.ucEVxccYdr02oNaNxZXlMlmfhjn.hFqS")
        //
        // .authorities(AuthorityUtils.createAuthorityList(AuthoritiesEnum.ACCESO.name(), AuthoritiesEnum.ADMIN.name()))
        //
        // .enabled(Boolean.TRUE)
        //
        // .accountNonExpired(true)
        //
        // .accountNonLocked(true)
        //
        // .credentialsNonExpired(true)
        //
        // .build();
        throw new UsernameNotFoundException("Username not found");
    }

}
