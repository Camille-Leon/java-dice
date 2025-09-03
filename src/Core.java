import java.util.Objects;
import java.util.Scanner;

public class Core {
    public static void main(String[] arguments) {
        Roller roller = new Roller();
        Scanner scanner = new Scanner(System.in);
        // 1d12 5d49 5d10
        while (true) {
            String input = scanner.nextLine();
            if (!Objects.equals(input, "")) {
                roller.printRoll(roller.parse(input));
                continue;
            }
            break;
        }
    }
}
