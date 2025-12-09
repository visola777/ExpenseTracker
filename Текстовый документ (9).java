import java.util.*;

public class Quotes {
    public static void main(String[] args) {
        String[] q = {
            "Stay hungry, stay foolish.",
            "Code is like humor.",
            "Simplicity is the soul of efficiency.",
            "Experience is the name everyone gives to mistakes."
        };

        Random r = new Random();
        System.out.println(q[r.nextInt(q.length)]);
    }
}
