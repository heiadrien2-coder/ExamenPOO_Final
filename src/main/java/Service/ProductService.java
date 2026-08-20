package Service;


import model.Product;
import java.util.List;

public interface ProductService {
    List<Product> getAll();
    Product getById(int id);
    Product create(Product p);
}
