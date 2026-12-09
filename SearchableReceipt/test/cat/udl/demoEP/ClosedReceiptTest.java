package cat.udl.demoEP;

import cat.udl.demoEP.dobles.FakeProductsDB;
import cat.udl.demoEP.exceptions.DoesNotExistException;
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
        return BigDecimal.valueOf(37.29);
    }

    @BeforeEach
    public void setUp() throws DoesNotExistException, IsClosedException {
        FakeProductsDB productsDB = new FakeProductsDB();
        productsDB.addProduct("P1", BigDecimal.valueOf(11.3));
        receipt = new Receipt(productsDB);
        receipt.addLine("P1", 3);
        receipt.addTaxes(BigDecimal.TEN);
    }

    @Test
    public void addLine_receiptIsClosed_throwsICE() {
        assertThrows(IsClosedException.class, () -> receipt.addLine("P1", 2));
    }

    @Test
    public void addTaxes_receiptIsClosed_throwsICE() {
        assertThrows(IsClosedException.class, () -> receipt.addTaxes(BigDecimal.TEN));
    }

    @Test
    public void getTotal_afterICE_returnsExpectedTotal() {
        assertThrows(IsClosedException.class, () -> receipt.addLine("P1", 1));
        assertEquals(0, receipt.getTotal().compareTo(getExpectedTotal()));
    }
}
