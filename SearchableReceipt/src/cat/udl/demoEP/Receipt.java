package cat.udl.demoEP;

import cat.udl.demoEP.exceptions.DoesNotExistException;
import cat.udl.demoEP.exceptions.IsClosedException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Receipt {

    private ProductsDB productsDB;

    private List<ReceiptLine> receipt;
    private ReceiptState state;
    private BigDecimal tax;

    public Receipt(ProductsDB productsDB) {
        this.productsDB = productsDB;
        this.receipt = new ArrayList<>();
        this.state = ReceiptState.OPEN;
        this.tax = BigDecimal.ZERO;
    }

    public void addLine(String productID, int numUnits) throws IsClosedException, DoesNotExistException {
        if (state == ReceiptState.CLOSED)
            throw new IsClosedException("El rebut ja està tancat! No es poden afegir línies.");
        BigDecimal pricePerUnit = productsDB.getPrice(productID);
        receipt.add(new ReceiptLine(pricePerUnit, numUnits));
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException {
        if (state == ReceiptState.CLOSED)
            throw new IsClosedException("El rebut ja està tancat! No es pot afegir la taxa.");
        this.tax = percent;
        this.state = ReceiptState.CLOSED;
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (ReceiptLine rl: receipt) {
            total = total.add(rl.pricePerUnit.multiply(BigDecimal.valueOf(rl.numUnits)));
        }
        BigDecimal coeficient = BigDecimal.ONE.add(tax.movePointLeft(2));
        return total.multiply(coeficient);
    }

    private class ReceiptLine {

        private BigDecimal pricePerUnit;
        private int numUnits;

        public ReceiptLine(BigDecimal pricePerUnit, int numUnits) {
            this.pricePerUnit = pricePerUnit;
            this.numUnits = numUnits;
        }

    }

    private enum ReceiptState {
        OPEN, CLOSED;
    }
}
