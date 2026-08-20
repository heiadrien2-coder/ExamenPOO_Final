package dao;

import model.MovementType;
import model.StockMovement;

import java.util.List;

public interface StockMovementDao {

    List<StockMovement> findAll(MovementType type);
    List<StockMovement> findByProductId(String productId);
    void save(StockMovement sm);
    int computeStockByProductId(String productId);
}
