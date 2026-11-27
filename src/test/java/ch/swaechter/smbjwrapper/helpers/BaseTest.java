package ch.swaechter.smbjwrapper.helpers;

import com.hierynomus.smbj.auth.AuthenticationContext;

import java.util.Date;
import java.util.UUID;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public abstract class BaseTest {

    public static Stream<TestConnection> getTestConnections() {
        return Stream.of(
            new TestConnection("127.0.0.1", "Share", new AuthenticationContext("secasign", "123456aAbB".toCharArray(), ""))
        );
    }

    public static String buildUniquePath() {
        return "Transfer_" + UUID.randomUUID();
    }

    public static void isDateBetweenDates(Date beforeDate, Date givenDate, Date afterDate) {
        assertTrue(beforeDate.before(givenDate));
        assertTrue(afterDate.after(givenDate));
    }
}
