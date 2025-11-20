import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {

    @Test
    public void shouldNotBeBlockedWhenCreated() {
        BankAccount account = new BankAccount("a", "b");
        assertFalse(account.isBlocked());
    }

    @Test
    public void shouldReturnZeroAmountAfterActivation() {
        BankAccount account = new BankAccount("a", "b");
        account.activate("RUB");
        assertEquals(Integer.valueOf(0), account.getAmount());
        assertEquals("RUB", account.getCurrency());
    }

    @Test
    public void shouldBeBlockedAfterBlockIsCalled() {
        BankAccount account = new BankAccount("Denis", "Ivanov");
        account.block();
        assertTrue(account.isBlocked());
    }

    @Test
    public void shouldReturnFirstNameThenSecondName() {
        BankAccount account = new BankAccount("Denis", "Ivanov");
        String[] fullName = account.getFullName();
        assertArrayEquals(new String[]{"Denis", "Ivanov"}, fullName);
    }

    @Test
    public void shouldReturnNullCurrencyWhenNotActive() {
        BankAccount account = new BankAccount("Denis", "Ivanov");
        assertNull(account.getCurrency());
    }
}