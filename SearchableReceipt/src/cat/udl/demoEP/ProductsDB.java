package cat.udl.demoEP;

import cat.udl.demoEP.exceptions.DoesNotExistException;

import java.math.BigDecimal;

public interface ProductsDB {

    public BigDecimal getPrice(String productID) throws DoesNotExistException;

}
