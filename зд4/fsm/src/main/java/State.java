/**
 * Стани автомата для пошуку підрядка "TEST".
 * <pre>
 *   S0 --T--> S1 --E--> S2 --S--> S3 --T--> F (кінцевий, поглинаючий)
 * </pre>
 * Стан = довжина найдовшого префікса "TEST", яким закінчується прочитаний текст (0..3), або F.
 */
public enum State {
    S0("0"), S1("1"), S2("2"), S3("3"), F("F");

    private final String label;

    State(String label) { this.label = label; }

    /** Функція переходів: наступний стан за поточним станом і прийнятим символом. */
    public State next(char c) {
        switch (this) {
            case S0: return c == 'T' ? S1 : S0;
            case S1: return c == 'E' ? S2 : (c == 'T' ? S1 : S0);   // "TT": нова 'T' = початок нового збігу
            case S2: return c == 'S' ? S3 : (c == 'T' ? S1 : S0);   // "TET": 'T' знову початок
            case S3: return c == 'T' ? F : S0;
            case F:  return F;                                      // знайшли — залишаємось у F назавжди
            default: throw new IllegalStateException("Невідомий стан " + this);
        }
    }

    @Override
    public String toString() { return label; }
}
