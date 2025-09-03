import java.util.ArrayList;
import java.util.Random;

public class DiceSet {
    Die[] dice;
    int sides;
    public DiceSet(int count, int sides) {
        dice = new Die[count];
        for (int dieIndex = 0; dieIndex < count; dieIndex++) {
            dice[dieIndex] = new Die(sides);
        }

        this.sides = sides;
    }

    public void printRoll(int[] rollResults) {
        StringBuilder rollResultStringBuilder = new StringBuilder("Rolled " + dice.length + " " + sides + " sided die. Got a ");

        System.out.println("Roll results length: " + rollResults.length);
        System.out.println("Dice array length: " + rollResults.length);

        if (dice.length != 1) {
            for (int rollResult : rollResults) {
                if (rollResult == rollResults[rollResults.length - 1]) {
                    rollResultStringBuilder.append("and a ").append(rollResult);
                    break;
                }
                rollResultStringBuilder.append(rollResult).append(", ");
            }
        } else {
            rollResultStringBuilder.append(rollResults[0]);
        }

        rollResultStringBuilder.append(".");

        System.out.println(rollResultStringBuilder.toString());
    }

    public int[] roll(Random random) {
        int[] rollResults = new int[dice.length];

        for (int dieIndex = 0; dieIndex < dice.length; dieIndex++) {
            rollResults[dieIndex] = dice[dieIndex].roll(random);
        }

        return rollResults;
    }
}
