package edu.adaptive.persistence;

import edu.adaptive.domain.ExecutionLog;
import edu.adaptive.domain.LogRepository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcLogRepository implements LogRepository {
    private final ConnectionFactory cf;

    public JdbcLogRepository(ConnectionFactory cf) { this.cf = cf; }

    @Override public ExecutionLog save(ExecutionLog l) {
        String sql = "INSERT INTO execution_log(document_id,strategy_id,reason,latency_ms,success) VALUES(?,?,?,?,?)";
        try (Connection c = cf.get(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, l.documentId());
            ps.setString(2, l.strategyId());
            ps.setString(3, l.reason());
            ps.setLong(4, l.latencyMs());
            ps.setBoolean(5, l.success());
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                k.next();
                return new ExecutionLog(k.getLong(1), l.documentId(), l.strategyId(), l.reason(), l.latencyMs(), l.success());
            }
        } catch (SQLException e) {
            throw new PersistenceException("save", e);
        }
    }

    @Override public Optional<ExecutionLog> findById(long id) {
        try (Connection c = cf.get(); PreparedStatement ps = c.prepareStatement("SELECT * FROM execution_log WHERE id=?")) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(map(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new PersistenceException("findById", e);
        }
    }

    @Override public List<ExecutionLog> findAll() {
        List<ExecutionLog> out = new ArrayList<>();
        try (Connection c = cf.get(); Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM execution_log ORDER BY id")) {
            while (rs.next()) out.add(map(rs));
            return out;
        } catch (SQLException e) {
            throw new PersistenceException("findAll", e);
        }
    }

    @Override public boolean updateReason(long id, String reason) {
        try (Connection c = cf.get(); PreparedStatement ps = c.prepareStatement("UPDATE execution_log SET reason=? WHERE id=?")) {
            ps.setString(1, reason);
            ps.setLong(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new PersistenceException("updateReason", e);
        }
    }

    @Override public boolean delete(long id) {
        try (Connection c = cf.get(); PreparedStatement ps = c.prepareStatement("DELETE FROM execution_log WHERE id=?")) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new PersistenceException("delete", e);
        }
    }

    private static ExecutionLog map(ResultSet rs) throws SQLException {
        return new ExecutionLog(rs.getLong("id"), rs.getString("document_id"), rs.getString("strategy_id"),
            rs.getString("reason"), rs.getLong("latency_ms"), rs.getBoolean("success"));
    }
}
