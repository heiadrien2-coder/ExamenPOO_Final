package dao.Impl;

import dao.StockMovementDao;
import model.MovementType;
import model.StockMovement;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;
@Repository
public class StockMovementDaoImpl implements StockMovementDao {
    private final JdbcTemplate jdbcTemplate;

    public StockMovementDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<StockMovement> findAll(MovementType type) {
        if (type == null) {
            String sql = "SELECT * FROM stock_movement ORDER BY created_at DESC";
            return jdbcTemplate.query(sql, new StockMovementRowMapper());
        }
        String sql = "SELECT * FROM stock_movement WHERE movement_type = ? ORDER BY created_at DESC";
        return jdbcTemplate.query(sql, new StockMovementRowMapper(), type.name());
    }

    @Override
    public List<StockMovement> findByProductId(String productId) {
        String sql = "SELECT * FROM stock_movement WHERE product_id = ? ORDER BY created_at DESC";
        return jdbcTemplate.query(sql, new StockMovementRowMapper(), productId);
    }

    @Override
    public void save(StockMovement sm) {
        String sql = "INSERT INTO stock_movement (id, created_at, movement_type, quantity, product_id) " +
                "VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                sm.getId(),
                Timestamp.from(sm.getCreatedAt()),
                sm.getMovementType().name(),
                sm.getQuantity(),
                sm.getProductId());
    }

    @Override
    public int computeStockByProductId(String productId) {
        String sql =
                "SELECT COALESCE(SUM(CASE WHEN movement_type = 'IN'  THEN quantity ELSE 0 END), 0) " +
                        "     - COALESCE(SUM(CASE WHEN movement_type = 'OUT' THEN quantity ELSE 0 END), 0) " +
                        "FROM stock_movement WHERE product_id = ?";
        Integer stock = jdbcTemplate.queryForObject(sql, Integer.class, productId);
        return stock != null ? stock : 0;
    }
}
