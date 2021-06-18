package es.gossan.telefonia.mm.reseller.app.services.security;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

@Service
public class AuthorityServiceImpl implements AuthorityServices {

    @Override
    public List<String> findAll() {
        return Stream.of(AuthoritiesEnum.values()).map(auth -> auth.name()).collect(Collectors.toList());
    }

}
