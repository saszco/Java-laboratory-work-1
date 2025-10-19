public class BinaryConverter {
    public String convertToBinary(int input) {
        if (input == 0) {
            return "0";
        }

        StringBuilder binary = new StringBuilder();

        int value = input;

        while (value > 0) {
            int bit = value % 2;
            binary.append(bit);
            value /= 2;
        }

        return binary.reverse().toString();
    }
}
