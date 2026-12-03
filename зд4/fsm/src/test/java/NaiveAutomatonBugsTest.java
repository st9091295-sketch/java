import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Документує знайдені помилки: усі ці рядки містять TEST, але наївний автомат не повертає F. */
class NaiveAutomatonBugsTest {

    @ParameterizedTest(name = "наївний автомат на \"{0}\" помилково дає {1}")
    @CsvSource({
            "TTEST, 1",
            "TETEST, 1",
            "TESTa, 0",
            "TESTTEST, 1"
    })
    void naiveVersionFailsOnTricky(String input, String naiveResult) {
        Assertions.assertEquals(naiveResult, new NaiveTestAutomaton().process(input));
        Assertions.assertTrue(input.contains("TEST"));
        Assertions.assertEquals("F", new TestAutomaton().process(input).toString(),
                "Виправлений автомат має знайти TEST");
    }
}
