package CalculatorUsingCommandDP;

public class AddOperation extends Operation {
    private int currentValue;

    public AddOperation(int currentValue) {
        this.currentValue = currentValue;
    }

    @Override
    public int execute(int value) {
        return value + currentValue;
    }

    @Override
    public int undo(int value) {
        return value - currentValue;
    }
}
