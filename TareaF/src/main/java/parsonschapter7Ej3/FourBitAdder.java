package parsonschapter7Ej3;

public class FourBitAdder {
    private FullAdder[] adders = new FullAdder[4];
    private int[] sum = new int[4];
    private int carryOut;

    public FourBitAdder() {
        for (int i = 0; i < 4; i++) {
            adders[i] = new FullAdder();
        }
    }

    // inputs: two 4-bit numbers (arrays of bits, least significant bit first)
    public void add(int[] A, int[] B) {
        int carryIn = 0;

        for (int i = 0; i < 4; i++) {
            adders[i].setInput(A[i], B[i], carryIn);
            sum[i] = adders[i].getSum();
            carryIn = adders[i].getCarryOut();
        }

        carryOut = carryIn;
    }

    public int[] getSum() {
        return sum;
    }

    public int getCarryOut() {
        return carryOut;
    }
}
