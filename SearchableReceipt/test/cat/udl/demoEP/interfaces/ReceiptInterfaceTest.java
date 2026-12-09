package cat.udl.demoEP.interfaces;

import cat.udl.demoEP.Receipt;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public interface ReceiptInterfaceTest {
    Receipt getReceipt();
    BigDecimal getExpectedTotal();

    @Test
    default void getTotal_nothingIsDone_returnsExpectedTotal() {
        assertEquals(0, getReceipt().getTotal().compareTo(getExpectedTotal()));
    }
}
