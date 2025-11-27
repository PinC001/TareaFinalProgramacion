package parsonschapter7Ej3;

public class FullAdder {
    private HalfAdder halfAdder1 = new HalfAdder();
    private HalfAdder halfAdder2 = new HalfAdder();
    private OrGate orGate = new OrGate();

    private int sum;
    private int carryOut;

    // inputs: bit1, bit2, carryIn
    public void setInput(int a, int b, int carryIn) {
        // First half adder: add a and b
        halfAdder1.setInput(a, b);

        // Second half adder: add sum from first half adder and carryIn
        halfAdder2.setInput(halfAdder1.getResult(), carryIn);

        // Final sum
        sum = halfAdder2.getResult();

        // Carry out = carry from first HA OR carry from second HA
        carryOut = orGate.getOutput(halfAdder1.getCarry(), halfAdder2.getCarry());
    }

    public int getSum() {
        return sum;
    }

    public int getCarryOut() {
        return carryOut;
    }
}
