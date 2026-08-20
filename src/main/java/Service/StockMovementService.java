package Service;

import model.MovementType;
import model.StockMovement;

import java.util.List;

public interface StockMovementService {

    List<StockMovement> getAll(MovementType type);
    List<StockMovement> getByProductId(String productId);
    StockMovement create(StockMovement sm);
    int getStockByProductId(String productId);
}
