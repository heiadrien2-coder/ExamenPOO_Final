package dao;

import model.Product;

import java.util.List;

public interface PorductDao {
    List<Product> findAll();
    Product findById(String id);
    void save(Product p);
    void update(Product p);
    void deleteById(String id);
    boolean existsById(String id);
}
