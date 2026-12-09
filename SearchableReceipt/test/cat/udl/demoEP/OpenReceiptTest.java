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

public class OpenReceiptTest implements ReceiptInterfaceTest {

    private Receipt receipt;

    @Override
    public Receipt getReceipt() {
        return receipt;
    }

    @Override
    public BigDecimal getExpectedTotal() {
        return BigDecimal.ZERO;
    }

    @BeforeEach
    public void setUp() {
        FakeProductsDB productsDB = new FakeProductsDB();
        productsDB.addProduct("P1", BigDecimal.valueOf(11.3));
        productsDB.addProduct("P2", BigDecimal.valueOf(3));
        productsDB.addProduct("P3", BigDecimal.valueOf(100));
        receipt = new Receipt(productsDB);
    }

    @Test
    public void addLine_nonExistingProductID_throwsDNEE() {
        assertThrows(DoesNotExistException.class, () -> receipt.addLine("O2", 2));
    }

    @Test
    public void getTotal_oneLineAddedWithoutTax_returnsExpectedTotal() throws IsClosedException, DoesNotExistException {
        receipt.addLine("P2", 3);
        receipt.addTaxes(BigDecimal.ZERO);
        assertEquals(0, new BigDecimal("9").compareTo(receipt.getTotal()));
    }

    @Test
    public void getTotal_twoLinesAddedWithoutTax_returnsExpectedTotal() throws IsClosedException, DoesNotExistException {
        receipt.addLine("P3", 3);
        receipt.addLine("P2", 2);
        receipt.addTaxes(BigDecimal.ZERO);
        assertEquals(0, new BigDecimal("306").compareTo(receipt.getTotal()));
    }

    @Test
    public void getTotal_oneLineAddedWithTax_returnsExpectedTotal() throws IsClosedException, DoesNotExistException {
        receipt.addLine("P1", 3);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertEquals(0, new BigDecimal("41.019").compareTo(receipt.getTotal()));
    }

    @Test
    public void getTotal_twoLinesAddedWithTax_returnsExpectedTotal() throws IsClosedException, DoesNotExistException {
        receipt.addLine("P2", 3);
        receipt.addLine("P1", 2);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertEquals(0, new BigDecimal("38.236").compareTo(receipt.getTotal()));
    }

    @Test
    public void getTotal_twoLinesAddedWithoutTaxInDifferentTime_returnsExpectedTotal() throws IsClosedException, DoesNotExistException {
        assertEquals(0, new BigDecimal("0").compareTo(receipt.getTotal()));
        receipt.addLine("P1", 3);
        assertEquals(0, new BigDecimal("33.9").compareTo(receipt.getTotal()));
        receipt.addLine("P3", 2);
        assertEquals(0, new BigDecimal("233.9").compareTo(receipt.getTotal()));
    }

    @Test
    public void getTotal_twoLinesAddedWithTaxInDifferentTime_returnsExpectedTotal() throws IsClosedException, DoesNotExistException {
        assertEquals(0, new BigDecimal("0").compareTo(receipt.getTotal()));
        receipt.addLine("P2", 3);
        assertEquals(0, new BigDecimal("9").compareTo(receipt.getTotal()));
        receipt.addLine("P3", 2);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertEquals(0, new BigDecimal("252.89").compareTo(receipt.getTotal()));
    }

    @Test
    public void getTotal_oneLineAddedWithDecimalTax_returnsExpectedTotal() throws IsClosedException, DoesNotExistException {
        receipt.addLine("P2", 2);
        receipt.addTaxes(BigDecimal.valueOf(10.5));
        assertEquals(0, new BigDecimal("6.63").compareTo(receipt.getTotal()));
    }

    @Test
    public void addLine_addLineAfterClosingReceipt_throwsICE() throws IsClosedException, DoesNotExistException {
        receipt.addLine("P3", 3);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertThrows(IsClosedException.class, () -> receipt.addLine("P2", 1));
    }

    @Test
    public void getTotal_twoLinesSameProductAddedWithTax_returnsExpectedTotal() throws IsClosedException, DoesNotExistException {
        receipt.addLine("P2", 3);
        receipt.addLine("P2", 2);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertEquals(0, new BigDecimal("18.15").compareTo(receipt.getTotal()));
    }

    @Test
    public void getTotal_twoLinesSameProductAddedWithTaxInDifferentTime_returnsExpectedTotal() throws IsClosedException, DoesNotExistException {
        assertEquals(0, new BigDecimal("0").compareTo(receipt.getTotal()));
        receipt.addLine("P2", 3);
        assertEquals(0, new BigDecimal("9").compareTo(receipt.getTotal()));
        receipt.addLine("P2", 2);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertEquals(0, new BigDecimal("18.15").compareTo(receipt.getTotal()));
    }
}
