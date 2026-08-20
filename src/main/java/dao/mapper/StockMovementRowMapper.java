package dao.mapper;

import model.MovementType;
import model.StockMovement;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class StockMovementRowMapper implements RowMapper<StockMovement> {
    @Override
    public StockMovement mapRow(ResultSet rs, int rowNum) throws SQLException {
        StockMovement sm = new StockMovement();
        sm.setId(rs.getString("id"));

        Timestamp createdAt = rs.getTimestamp("created_at");
        sm.setCreatedAt(createdAt != null ? createdAt.toInstant().getNano() : null);

        sm.setMovementType(MovementType.valueOf(rs.getString("movement_type")));
        sm.setQuantity(rs.getInt("quantity"));
        sm.setProductId(rs.getString("product_id"));
        return sm;
    }
}

