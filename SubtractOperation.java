package CalculatorUsingCommandDP;

public class SubtractOperation extends Operation {
    private int currentValue;

    public SubtractOperation(int currentValue) {
        this.currentValue = currentValue;
    }

    @Override
    public int execute(int value) {
        return value - currentValue;
    }

    @Override
    public int undo(int value) {
        return value + currentValue;
    }

}
