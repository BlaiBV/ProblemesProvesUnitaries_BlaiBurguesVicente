package cat.udl.demoEP;

import cat.udl.demoEP.exceptions.IsClosedException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Receipt {

    private static class ReceiptLine {
        private BigDecimal pricePerUnit;
        private int numUnits;

        public ReceiptLine (BigDecimal pricePerUnit, int numUnits) {
            this.pricePerUnit = pricePerUnit;
            this.numUnits = numUnits;
        }
    }

    public enum State {
        OPEN, CLOSED;
    }

    private List<ReceiptLine> receipt;
    private State state;
    private BigDecimal taxes;

    public Receipt() {
        receipt = new ArrayList<>();
        state = State.OPEN;
        taxes = BigDecimal.ZERO;
    }

    public void addLine(BigDecimal pricePerUnit, int numUnits) throws IsClosedException {
        if (state == State.CLOSED)
            throw new IsClosedException("El rebut ja està tancat!");
        receipt.add(new ReceiptLine(pricePerUnit, numUnits));
    }

    public void addTaxes (BigDecimal percent) throws IsClosedException {
        if (state == State.CLOSED)
            throw new IsClosedException("El rebut ja està tancat!");
        taxes = percent;
        state = State.CLOSED;
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (ReceiptLine rl: receipt) {
            total = total.add(rl.pricePerUnit.multiply(BigDecimal.valueOf(rl.numUnits)));
        }
        BigDecimal coeficient = BigDecimal.ONE.add(taxes.movePointLeft(2));
        return total.multiply(coeficient);
    }

}
