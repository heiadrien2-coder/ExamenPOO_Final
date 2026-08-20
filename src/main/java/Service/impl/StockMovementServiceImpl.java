package Service.impl;

import Service.StockMovementService;
import model.MovementType;
import model.StockMovement;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class StockMovementServiceImpl implements StockMovementService {
    private final StockMovementDao stockMovementDao;
    private final ProductDao productDao;

    public StockMovementServiceImpl(StockMovementDao stockMovementDao, ProductDao productDao) {
        this.stockMovementDao = stockMovementDao;
        this.productDao = productDao;
    }

    @Override
    public List<StockMovement> getAll(MovementType type) {
        return stockMovementDao.findAll(type);
    }

    @Override
    public List<StockMovement> getByProductId(String productId) {
        checkProductExists(productId);
        return stockMovementDao.findByProductId(productId);
    }

    @Override
    public StockMovement create(StockMovement sm) {
        checkProductExists(sm.getProductId());

        if (sm.getQuantity() <= 0) {
            throw new IllegalArgumentException("La quantité doit être strictement positive");
        }
        if (sm.getMovementType() == null) {
            throw new IllegalArgumentException("Le type de mouvement (IN/OUT) est requis");
        }

        if (sm.getId() == null || sm.getId().isBlank()) {
            sm.setId(UUID.randomUUID().toString());
        }
        if (sm.getCreatedAt() == null) {
            sm.setCreatedAt(Instant.now());
        }

        stockMovementDao.save(sm);
        return sm;
    }

    @Override
    public int getStockByProductId(String productId) {
        checkProductExists(productId);
        return stockMovementDao.computeStockByProductId(productId);
    }

    private void checkProductExists(String productId) {
        if (!productDao.existsById(productId)) {
            throw new ProductNotFoundException("Produit introuvable avec id : " + productId);
        }
    }
}
