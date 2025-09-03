import java.util.ArrayList;
import java.util.Random;

public class Roller {
    private enum DieInfo {COUNT, NUMBER}

    private enum Flags {MIN, MAX, SUM}
    private enum FlagInfo {CHAR, FLAG}

    private final Random random = new Random();

    public ArrayList<DiceSet> parse(String input) {
        ArrayList<DiceSet> diceSets = new ArrayList<DiceSet>();

        String[] inputDice = input.split("\\s+");
        for (String inputDie : inputDice) {
            /*
            ArrayList<Flags> flags = new ArrayList<Flags>();
            if (inputDie.contains("+")) {
                flags.add(Flags.MAX);
            }
            if (inputDie.contains("-")) {
                flags.add(Flags.MIN);
            }
             */

            String[] inputDieInfo = inputDie.split("d");
            diceSets.add(new DiceSet(
                    Integer.parseInt(inputDieInfo[DieInfo.COUNT.ordinal()]),
                    Integer.parseInt(inputDieInfo[DieInfo.NUMBER.ordinal()])
            ));
        }

        return diceSets;
    }

    public void printRoll(ArrayList<DiceSet> diceSets) {
        for (DiceSet diceSet : diceSets) {
            diceSet.printRoll(diceSet.roll(random));
        }
    }
}
