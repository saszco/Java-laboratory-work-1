public class BinaryAnalyzer {
    public static class Result {
        public final int prime;
        public final String binary;
        public final int onesCount;

        public Result(int prime, String binary, int onesCount) {
            this.prime = prime;
            this.binary = binary;
            this.onesCount = onesCount;
        }
    }

    public int countOnes(String binary) {
        int count = 0;
        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1') {
                count++;
            }
        }
        return count;
    }

    public Result findPrimeWithMaxOnes(int[] primes, BinaryConverter converter) {
        int bestPrime = -1;
        String bestBinary = null;
        int bestOnesCount = -1;

        for (int i = 0; i < primes.length; i++) {
            int p = primes[i];
            String binary = converter.convertToBinary(p);
            int ones = countOnes(binary);

            if (ones > bestOnesCount || (ones == bestOnesCount && p > bestPrime)) {
                bestOnesCount = ones;
                bestPrime = p;
                bestBinary = binary;
            }
        }
        return new Result(bestPrime, bestBinary, bestOnesCount);
    }
}
