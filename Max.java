import java.util.Arrays;
public class Max {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: java Max <numbers>");
            return;
        }
        int max = Integer.MIN_VALUE;
        for (String arg : args) {
            int value = Integer.parseInt(arg);
            if (value > max) {
                max = value;
            }
        }
        System.out.println("Count: " + args.length);
        System.out.println("Max: " + max);
        
        
        for (String i : args) {
            int sum = 0;
            sum += args[i];
        }
        System.out.println("Sum: " + sum);
    }
}
