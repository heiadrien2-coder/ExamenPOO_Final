package Service.impl;

package service;

import dao.ProductDao;
import model.Product;
import exception.ProductNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductDaoService productDao;
    public ProductServiceImpl(ProductDao productDao) {
        this.productDao = productDao;
    }

    @Override
    public List<Product> getAll() {
        return productDao.findAll();
    }

    @Override
    public Product getById(int id) {
        Product p = productDao.findById(id);
        if (p == null) {
            throw new ProductNotFoundException("Produit introuvable avec id : " + id);
        }
        return p;
    }

    @Override
    public Product create(Product p) {
        productDao.save(p);
        return p;
    }
}
