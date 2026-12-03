import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TestAutomatonTest {
    private final TestAutomaton automaton = new TestAutomaton();

    private void check(String input, String expected) {
        Assertions.assertEquals(expected, automaton.process(input).toString(),
                "Рядок \"" + (input.length() > 40 ? input.substring(0, 40) + "..." : input) + "\"");
    }

    // ---------- Базові випадки (приклади із завдання) ----------
    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "abcTESTabc, F",
            "abcTES, 3",
            "TEST, F",
            "xxTESTxx, F",
            "TESTabc, F",
            "abcTEST, F"
    })
    void basicCases(String input, String expected) {
        check(input, expected);
    }

    // ---------- Кожен проміжний стан ----------
    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "'', 0",
            "abc, 0",
            "T, 1",
            "TE, 2",
            "TES, 3",
            "abcT, 1",
            "abcTE, 2",
            "abcTES, 3"
    })
    void intermediateStates(String input, String expected) {
        check(input, expected);
    }

    // ---------- Рядки без слова TEST ----------
    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "TEXT, 1",
            "TEES, 0",
            "TEET, 1",
            "TESE, 0",
            "TSET, 1",
            "TEEST, 1",
            "hello world, 0",
            "'T E S T', 1",
            "'TE ST', 1",
            "12345, 0"
    })
    void stringsWithoutTest(String input, String expected) {
        check(input, expected);
    }

    // ---------- Регістр і схожі символи ----------
    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "test, 0",
            "Test, 0",
            "TesT, 1",
            "tEST, 1",
            "TEst, 0",
            "\u0422EST, 1",       // кирилична «Т» + EST — це НЕ слово TEST
            "TES\u0422, 0",       // кирилична «Т» в кінці
            "T\u0415ST, 1"        // кирилична «Е» посередині
    })
    void caseAndLookalikeCharacters(String input, String expected) {
        check(input, expected);
    }

    // ---------- Кілька входжень ----------
    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "TESTTEST, F",
            "TEST TEST, F",
            "TESTESTEST, F",
            "TES TEST, F",
            "TES TES, 3"
    })
    void multipleOccurrences(String input, String expected) {
        check(input, expected);
    }

    // ---------- Крайні випадки ----------
    @Test
    void nullInputThrows() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> automaton.process(null));
    }

    @Test
    void longStringWithTestAtTheEnd() {
        String input = "a".repeat(100_000) + "TEST";
        check(input, "F");
    }

    @Test
    void longStringWithoutTest() {
        check("TEX".repeat(50_000) + "TES", "3");   // TEST ніде не зустрічається, рядок закінчується на TES
    }

    @Test
    void containsTestHelper() {
        Assertions.assertTrue(automaton.containsTest("abcTESTabc"));
        Assertions.assertFalse(automaton.containsTest("abcTES"));
    }

    // ---------- Завдання 3*: рядки зі словом TEST, на яких наївний автомат помилявся ----------
    // Баг №1: при невідповідному символі стан скидався у 0, навіть якщо цей символ — 'T' (початок нового збігу).
    @ParameterizedTest(name = "\"{0}\" -> F")
    @CsvSource({
            "TTEST",
            "TTTEST",
            "TETEST",
            "TESTEST",
            "TEETEST",
            "TESTTEST",
            "TESTES TEST",
            "TETTEST"
    })
    void overlappingStartsMustReachF(String input) {
        check(input, "F");
    }

    // Баг №2: після досягнення F автомат продовжував працювати й міг вийти зі стану F.
    @ParameterizedTest(name = "\"{0}\" -> F")
    @CsvSource({
            "TESTa",
            "TESTabcdef",
            "TESTT",
            "TESTE",
            "TESTES",
            "TEST TEST test"
    })
    void fStateIsAbsorbing(String input) {
        check(input, "F");
    }

    // ---------- Тести окремої функції переходів ----------
    @ParameterizedTest(name = "{0} --{1}--> {2}")
    @CsvSource({
            "S0, T, S1", "S0, E, S0",
            "S1, E, S2", "S1, T, S1", "S1, S, S0",
            "S2, S, S3", "S2, T, S1", "S2, E, S0",
            "S3, T, F",  "S3, E, S0", "S3, S, S0",
            "F, T, F",   "F, x, F"
    })
    void transitionTable(String from, String symbol, String to) {
        Assertions.assertEquals(State.valueOf(to), State.valueOf(from).next(symbol.charAt(0)));
    }
}
