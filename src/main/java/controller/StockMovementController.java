package controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class StockMovementController {
    private final StockMovementService stockMovementService;

    public StockMovementController(StockMovementService stockMovementService) {
        this.stockMovementService = stockMovementService;
    }

    @GetMapping
    public List<StockMovement> getAll(@RequestParam(required = false) String type) {
        MovementType movementType = null;
        if (type != null && !type.isBlank()) {
            movementType = MovementType.valueOf(type.trim().toUpperCase());
        }
        return stockMovementService.getAll(movementType);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StockMovement create(@RequestBody StockMovement sm) {
        return stockMovementService.create(sm);
    }
}
