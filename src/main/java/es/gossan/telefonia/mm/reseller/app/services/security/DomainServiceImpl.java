package es.gossan.telefonia.mm.reseller.app.services.security;

import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.security.Domain;
import es.gossan.telefonia.mm.reseller.app.repositories.security.DomainRepository;

@Service
public class DomainServiceImpl implements DomainService {

    private static final int MAX_NAME = 200;

    @Autowired
    private MessagesUtils messagesUtils;

    @Autowired
    private DomainRepository domainRepository;

    public void save(Domain domain) throws RuleException {
        setUpDomain(domain);
        validateDomain(domain);
        domainRepository.save(domain);
    }

    private void setUpDomain(Domain domain) {
        if (StringUtils.isBlank(domain.getId())) {
            domain.setId(null);
        }
        domain.setName(StringUtils.trim(domain.getName()));
        if (domain.getConnectionData() != null) {
            domain.getConnectionData().setBranchId(StringUtils.trim(domain.getConnectionData().getBranchId()));
            domain.getConnectionData().setPosId(StringUtils.trim(domain.getConnectionData().getPosId()));
            domain.getConnectionData().setResellerId(StringUtils.trim(domain.getConnectionData().getResellerId()));
            domain.getConnectionData().setResellerPin(StringUtils.trim(domain.getConnectionData().getResellerPin()));
        }
    }

    private void validateDomain(Domain domain) throws RuleException {
        if (domain == null)
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.DOMAIN_RULE_EMPTY));

        if (StringUtils.isBlank(domain.getName()))
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.DOMAIN_RULE_NAME_EMPTY));

        if (domain.getName().length() > MAX_NAME)
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.DOMAIN_RULE_NAME_EMPTY));

        if (domain.getConnectionData() == null)
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.DOMAIN_RULE_CONN_EMPTY));

        // if (StringUtils.isBlank(domain.getConnectionData().getResellerId()))
        // throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.DOMAIN_RULE_ID_REQUIRED));
        if (!StringUtils.isBlank(domain.getConnectionData().getResellerId())
                && domain.getConnectionData().getResellerId().length() > Constantes.MasMovilInstructionLimits.RESELLER_ID)
            throw new RuleException(
                    messagesUtils.getMessage(FinalkeyProperties.DOMAIN_RULE_ID_SIZE, Constantes.MasMovilInstructionLimits.RESELLER_ID));

        // if (StringUtils.isBlank(domain.getConnectionData().getResellerPin()))
        // throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.DOMAIN_RULE_PIN_REQUIRED));
        if (!StringUtils.isBlank(domain.getConnectionData().getResellerPin())
                && domain.getConnectionData().getResellerPin().length() > Constantes.MasMovilInstructionLimits.PIN)
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.DOMAIN_RULE_PIN_SIZE, Constantes.MasMovilInstructionLimits.PIN));

        // if (StringUtils.isBlank(domain.getConnectionData().getBranchId()))
        // throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.DOMAIN_RULE_DISTRIBUIDOR_REQUIRED));
        if (!StringUtils.isBlank(domain.getConnectionData().getBranchId())
                && domain.getConnectionData().getBranchId().length() > Constantes.MasMovilInstructionLimits.BRANCH_ID)
            throw new RuleException(
                    messagesUtils.getMessage(FinalkeyProperties.DOMAIN_RULE_DISTRIBUIDOR_SIZE, Constantes.MasMovilInstructionLimits.BRANCH_ID));

        // if (StringUtils.isBlank(domain.getConnectionData().getPosId()))
        // throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.DOMAIN_RULE_PUNTO_VENTA_REQUIRED));
        if (!StringUtils.isBlank(domain.getConnectionData().getPosId())
                && domain.getConnectionData().getPosId().length() > Constantes.MasMovilInstructionLimits.POS_ID)
            throw new RuleException(
                    messagesUtils.getMessage(FinalkeyProperties.DOMAIN_RULE_PUNTO_VENTA_SIZE, Constantes.MasMovilInstructionLimits.POS_ID));

        if (StringUtils.isBlank(domain.getPathCDRS())) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.DOMAIN_PATH_CDR_REQUIRED));
        }
        // else {
        // File file = new File(domain.getPathCDRS());
        // if (!file.isDirectory() || !file.canWrite()) {
        // }
        // }
    }

    public Optional<Domain> findById(String id) {
        return domainRepository.findById(id);
    }

    public List<Domain> findAll() {
        return domainRepository.findAll();
    }

    public List<Domain> find(Domain domain) {
        return domainRepository.findAll(Example.of(domain));
    }

    public void delete(String id) {
        domainRepository.deleteById(id);
    }
}
