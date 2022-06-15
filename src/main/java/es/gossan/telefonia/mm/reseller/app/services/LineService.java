package es.gossan.telefonia.mm.reseller.app.services;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Example;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;

public interface LineService {

    Line save(Line line) throws RuleException, BusinessException;

    Optional<Line> findById(String id) throws RuleException, BusinessException;

    Optional<Line> findByIdNoDomain(String id) throws RuleException, BusinessException;

    List<Line> find(Line line) throws RuleException, BusinessException;

    List<Line> findAvailable(Line line) throws RuleException, BusinessException;

    List<Line> findAll(Example<Line> line) throws RuleException, BusinessException;

    List<Line> findActiveOrLastStatus(Line line) throws RuleException, BusinessException;

    List<Line> find(Line line, boolean productIdToLabel) throws RuleException, BusinessException;

    List<Line> findAvailable(Line line, boolean productIdToLabel) throws RuleException, BusinessException;

}
