import exception.HugeIntegerLengthOverflowException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class HugeIntegerTest {

    @Test
    public void testThatComparingHugeIntegerClassAreEqual() {
        Object hugeInteger = HugeInteger.parse("12345678909987543266669");
        assertEquals(HugeInteger.class, hugeInteger.getClass());

    }

    @Test
    public void testThatParseMethodReturnsHugeIntegerArray() {
        String number = "1234455534232323234343434232344546453424";
        assertEquals(number,  HugeInteger.parse(number).toString());
    }

    @Test
    public void testThatLengthOfStringPassedMoreThan40ThrowsException() {
        String number = """
            1231211324242424355353
            53535353532443563625235352336236
            36353535353535626263535353636353
            526253253""";
        assertThrows(HugeIntegerLengthOverflowException.class,()-> HugeInteger.parse(number));
    }


}
