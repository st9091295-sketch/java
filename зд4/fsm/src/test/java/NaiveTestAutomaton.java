/** Наївна (помилкова) реалізація — залишена в тестах, щоб показати, які рядки її ламають. */
class NaiveTestAutomaton {
    String process(String input) {
        int state = 0;                         // 0..3, 4 = F
        for (char c : input.toCharArray()) {
            switch (state) {
                case 0: state = (c == 'T') ? 1 : 0; break;
                case 1: state = (c == 'E') ? 2 : 0; break;   // БАГ: 'T' мало б давати стан 1
                case 2: state = (c == 'S') ? 3 : 0; break;   // БАГ: те саме
                case 3: state = (c == 'T') ? 4 : 0; break;
                default: state = 0;                          // БАГ: вихід зі стану F
            }
        }
        return state == 4 ? "F" : String.valueOf(state);
    }
}
