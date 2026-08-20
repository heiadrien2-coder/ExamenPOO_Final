package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class StockMovement {
    private String id;
    private Integer createdAt;
    private MovementType movementType;
    private int quantity;
    private String productId;

}
