import java.util.Random;

public class Die {
    public int sides;
    public Die(int sides) {
        this.sides = sides;
    }

    public int roll(Random random) {
        return random.nextInt(1, sides);
    }
}
