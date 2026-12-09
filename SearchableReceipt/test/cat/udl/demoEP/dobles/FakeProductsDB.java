package cat.udl.demoEP.dobles;

import cat.udl.demoEP.ProductsDB;
import cat.udl.demoEP.exceptions.DoesNotExistException;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class FakeProductsDB implements ProductsDB {

    private Map<String, Product> products;

    public FakeProductsDB() {
        products = new HashMap<>();
    }

    @Override
    public BigDecimal getPrice(String productID) throws DoesNotExistException {
        if (!products.containsKey(productID))
            throw new DoesNotExistException("L'identificador del producte no existeix a la base de dades!");
        return products.get(productID).pricePerUnit;
    }

    public void addProduct(String productID, BigDecimal pricePerUnit) {
        Product product = new Product(pricePerUnit);
        products.put(productID, product);
    }

    private class Product {
        private BigDecimal pricePerUnit;

        public Product(BigDecimal pricePerUnit) {
            this.pricePerUnit = pricePerUnit;
        }
    }

}
