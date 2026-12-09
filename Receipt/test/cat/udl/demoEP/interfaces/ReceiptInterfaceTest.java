package cat.udl.demoEP.interfaces;

import cat.udl.demoEP.Receipt;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public interface ReceiptInterfaceTest {
    Receipt getReceipt();
    BigDecimal getExpectedTotal();

    @Test
    default void getTotal_nothingIsDone_returnsExpectedTotal() {
        Receipt receipt = getReceipt();
        assertEquals(0, receipt.getTotal().compareTo(getExpectedTotal()));
    }
}
