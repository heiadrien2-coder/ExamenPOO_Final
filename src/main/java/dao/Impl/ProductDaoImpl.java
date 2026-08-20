package dao.Impl;

import model.Product;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class ProductDaoImpl {
    private final JdbcTemplate jdbcTemplate;

    public ProductDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Product> findAll() {
        String sql = "SELECT * FROM product";
        return jdbcTemplate.query(sql, new ProductRowMapper());
    }

    @Override
    public Product findById(String id) {
        String sql = "SELECT * FROM product WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new ProductRowMapper(), id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public void save(Product p) {
        String sql = "INSERT INTO product (id, name, description, unit_price) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, p.getId(), p.getName(), p.getDescription(), p.getUnitPrice());
    }

    @Override
    public void update(Product p) {
        String sql = "UPDATE product SET name = ?, description = ?, unit_price = ? WHERE id = ?";
        jdbcTemplate.update(sql, p.getName(), p.getDescription(), p.getUnitPrice(), p.getId());
    }

    @Override
    public void deleteById(String id) {
        String sql = "DELETE FROM product WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    @Override
    public boolean existsById(String id) {
        String sql = "SELECT COUNT(*) FROM product WHERE id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, id);
        return count != null && count > 0;
    }
}
