/** Скінченний автомат: читає рядок символ за символом і повертає кінцевий стан. */
public class TestAutomaton {

    /** Повертає стан, у якому автомат опинився після обробки всіх символів. */
    public State process(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Вхідний рядок не може бути null");
        }
        State state = State.S0;
        for (int i = 0; i < input.length(); i++) {
            state = state.next(input.charAt(i));
        }
        return state;
    }

    /** Зручна обгортка: чи містить рядок слово TEST. */
    public boolean containsTest(String input) {
        return process(input) == State.F;
    }
}
