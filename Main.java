public class Main {
    public static void main(String[] args) {
        PrimeService primeService = new PrimeService();
        BinaryConverter binaryConverter = new BinaryConverter();
        BinaryAnalyzer binaryAnalyzer = new BinaryAnalyzer();

        int n = primeService.readFromConsole();
        int[] primes = primeService.getPrimesUpTo(n);

        if (primes.length == 0) {
            System.out.println("No primes found up to " + n);
            return;
        }

        BinaryAnalyzer.Result best = binaryAnalyzer.findPrimeWithMaxOnes(primes, binaryConverter);

        System.out.println("n = " + n);
        System.out.println("Prime with max ones: " + best.prime);
        System.out.println("Binary representation: " + best.binary);
        System.out.println("Number of ones: " + best.onesCount);
    }
}
