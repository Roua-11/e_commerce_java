package dao;

import model.Product;
import java.util.List;

public interface ProductDAO {

    void addProduct(Product product);

    void updateProduct(Product product);

    void deleteProduct(int id);

    List<Product> getAllProducts();

    Product getProductById(String name);
}