package controller;

import Service.ProductService;
import Service.StockMovementService;
import lombok.AllArgsConstructor;
import model.Product;
import model.StockMovement;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
@AllArgsConstructor

public class ProductController {
    private final ProductService productService;
    private  final StockMovementService stockMovementService;


@GetMapping
public List<Product> getAll(){
    return productService.getAll();
}

@GetMapping("/{id}")
    public Product getById(@PathVariable String id){
        return productService.getById(String.valueOf(Integer.parseInt(id)));
    }
@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public Product get(@RequestBody Product p){
    return productService.create(p);
}

 @GetMapping("/{id}/stock-movement")
 public List<StockMovement> getStockMovement(@PathVariable String id){
    return stockMovementService.getByProductId(id);
 }

@GetMapping("/{id}/stock")
public Map<String, Object> getStock(@PathVariable String id){
    int stock = stockMovementService.getstockByProductId(id);
    return Map.of("productId", id, "stock", stock);
  }
}
