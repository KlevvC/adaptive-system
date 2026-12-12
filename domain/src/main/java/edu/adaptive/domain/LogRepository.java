package edu.adaptive.domain;

import java.util.List;
import java.util.Optional;

public interface LogRepository {
    ExecutionLog save(ExecutionLog log);
    Optional<ExecutionLog> findById(long id);
    List<ExecutionLog> findAll();
    boolean updateReason(long id, String reason);
    boolean delete(long id);
}
