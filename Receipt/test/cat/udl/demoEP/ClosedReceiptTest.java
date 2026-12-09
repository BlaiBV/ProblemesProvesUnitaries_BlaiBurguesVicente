package cat.udl.demoEP;

import cat.udl.demoEP.exceptions.IsClosedException;
import cat.udl.demoEP.interfaces.ReceiptInterfaceTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ClosedReceiptTest implements ReceiptInterfaceTest {

    private Receipt receipt;

    @Override
    public Receipt getReceipt() {
        return receipt;
    }

    @Override
    public BigDecimal getExpectedTotal() {
        return BigDecimal.valueOf(484).setScale(2);
    }

    @BeforeEach
    public void setUp() throws IsClosedException {
        receipt = new Receipt();
        receipt.addLine(BigDecimal.valueOf(100), 4);
        receipt.addTaxes(BigDecimal.valueOf(21));
    }

    @Test
    public void addLine_receiptIsClosed_throwsICE() {
        assertThrows(IsClosedException.class, () -> receipt.addLine(BigDecimal.ZERO, 1));
    }

    @Test
    public void addTaxes_receiptIsClosed_throwsICE() {
        assertThrows(IsClosedException.class, () -> receipt.addTaxes(BigDecimal.TEN));
    }

    @Test
    public void getTotal_afterICE_returnsExpectedTotal() {
        assertThrows(IsClosedException.class, () -> receipt.addLine(BigDecimal.TEN, 1));
        assertEquals(0, receipt.getTotal().compareTo(getExpectedTotal()));
    }

}
