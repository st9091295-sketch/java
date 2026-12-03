import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TestAutomaton automaton = new TestAutomaton();
        String[] examples = {"abcTESTabc", "abcTES", "TTEST", "TETEST", "test"};
        for (String s : examples) {
            System.out.println("\"" + s + "\" -> " + automaton.process(s));
        }
        System.out.println("\nВведіть рядок (порожній рядок — вихід):");
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.isEmpty()) break;
            System.out.println("-> " + automaton.process(line));
        }
    }
}
