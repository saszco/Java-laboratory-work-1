import java.util.Scanner;

public class PrimeService {
    public int readFromConsole() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter n:");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please try again: ");
            scanner.next();
        }

        int n = scanner.nextInt();

        if (n < 2) {
            System.out.println("n must be 2 or greater. Please try again: ");
            return readFromConsole();
        }

        return n;
    }

    public int[] getPrimesUpTo(int n) {
        if (n < 2) {
            return new int[0];
        }

        boolean[] isComposite = new boolean[n + 1];
        isComposite[0] = true;
        isComposite[1] = true;

        for (int i = 2; i * i <= n; i++) {
            if (!isComposite[i]) {
                for (int multiple = i * i; multiple <= n; multiple += i) {
                    isComposite[multiple] = true;
                }
            }
        }

        int count = 0;

        for (int i = 2; i <= n; i++) {
            if (!isComposite[i]) {
                count++;
            }
        }

        int[] primes = new int[count];

        int index = 0;
        for (int i = 2; i <= n; i++) {
            if (!isComposite[i]) {
                primes[index++] = i;
            }
        }

        return primes;
    }

}
