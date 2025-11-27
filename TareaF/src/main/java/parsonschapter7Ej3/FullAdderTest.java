package parsonschapter7Ej3;

public class FullAdderTest {
    public static void main(String[] args) {
        FourBitAdder adder = new FourBitAdder();

        // Example: 4-bit numbers (LSB first)
        int[] A = {1, 0, 1, 1}; // binary 1101 (13)
        int[] B = {1, 1, 0, 1}; // binary 1011 (11)

        adder.add(A, B);

        int[] result = adder.getSum();
        System.out.print("Sum = ");
        for (int i = 3; i >= 0; i--) { // print MSB first
            System.out.print(result[i]);
        }
        System.out.println(" CarryOut = " + adder.getCarryOut());
    }
}
