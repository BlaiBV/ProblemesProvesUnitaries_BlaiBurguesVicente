package cat.udl.demoEP;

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
        return BigDecimal.ZERO.setScale(2);
    }

    @BeforeEach
    public void setUp() {
        receipt = new Receipt();
    }

    @Test
    public void getTotal_oneLineAddedWithoutTax_returnsExpectedTotal() throws IsClosedException {
        receipt.addLine(BigDecimal.TEN, 3);
        receipt.addTaxes(BigDecimal.ZERO);
        assertEquals(BigDecimal.valueOf(30).setScale(2), receipt.getTotal());
    }

    @Test
    public void getTotal_twoLinesAddedWithoutTax_returnsExpectedTotal() throws IsClosedException {
        receipt.addLine(BigDecimal.TEN, 3);
        receipt.addLine(BigDecimal.valueOf(3), 2);
        receipt.addTaxes(BigDecimal.ZERO);
        assertEquals(BigDecimal.valueOf(36).setScale(2), receipt.getTotal());
    }

    @Test
    public void getTotal_oneLineAddedWithTax_returnsExpectedTotal() throws IsClosedException {
        receipt.addLine(BigDecimal.TEN, 3);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertEquals(BigDecimal.valueOf(36.3).setScale(2), receipt.getTotal());
    }

    @Test
    public void getTotal_twoLinesAddedWithTax_returnsExpectedTotal() throws IsClosedException {
        receipt.addLine(BigDecimal.TEN, 3);
        receipt.addLine(BigDecimal.valueOf(3), 2);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertEquals(BigDecimal.valueOf(43.56), receipt.getTotal());
    }

    @Test
    public void getTotal_twoLinesAddedWithoutTaxInDifferentTime_returnsExpectedTotal() throws IsClosedException {
        assertEquals(BigDecimal.ZERO.setScale(2), receipt.getTotal());
        receipt.addLine(BigDecimal.TEN, 3);
        assertEquals(BigDecimal.valueOf(30).setScale(2), receipt.getTotal());
        receipt.addLine(BigDecimal.valueOf(3), 2);
        assertEquals(BigDecimal.valueOf(36).setScale(2), receipt.getTotal());
    }

    @Test
    public void getTotal_twoLinesAddedWithTaxInDifferentTime_returnsExpectedTotal() throws IsClosedException {
        assertEquals(BigDecimal.ZERO.setScale(2), receipt.getTotal());
        receipt.addLine(BigDecimal.TEN, 3);
        assertEquals(BigDecimal.valueOf(30).setScale(2), receipt.getTotal());
        receipt.addLine(BigDecimal.valueOf(3), 2);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertEquals(BigDecimal.valueOf(43.56).setScale(2), receipt.getTotal());
    }

    @Test
    public void addLine_addLineAfterClosingReceipt_throwsICE() throws IsClosedException {
        receipt.addLine(BigDecimal.TEN, 3);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertThrows(IsClosedException.class, () -> receipt.addLine(BigDecimal.ZERO, 1));
    }


}
