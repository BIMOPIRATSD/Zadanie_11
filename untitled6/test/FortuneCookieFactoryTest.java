import n3.FortuneConfig;
import n3.FortuneCookieFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FortuneCookieFactoryTest {

    private FortuneCookieFactory factory;
    private final ArrayList<String> positive;
    private final ArrayList<String> negative;
    private final FortuneConfig config;

    public FortuneCookieFactoryTest() {

        positive = new ArrayList<>();
        positive.add("positive");
        negative = new ArrayList<>();
        negative.add("negative");
        config = new FortuneConfig(true);
    }

    @BeforeEach
    public void beforeEach() {
        factory = new FortuneCookieFactory(config, positive, negative);
    }

    @Test
    public void shouldIncrementCountByOneAfterOneCookieBaked() {
        factory.bakeFortuneCookie();
        assertEquals(1, factory.getCookiesBaked());
    }

    @Test
    public void shouldIncrementCountByTwoAfterTwoCookiesBaked() {
        factory.bakeFortuneCookie();
        factory.bakeFortuneCookie();
        assertEquals(2, factory.getCookiesBaked());
    }

    @Test
    public void shouldSetCounterToZeroAfterResetCookieCreatedCall() {
        factory.bakeFortuneCookie();  // cookiesBaked = 1
        assertEquals(1, factory.getCookiesBaked());

        factory.resetCookiesCreated();  // сброс
        assertEquals(0, factory.getCookiesBaked());
    }
}