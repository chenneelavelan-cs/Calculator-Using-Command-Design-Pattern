package CalculatorUsingCommandDP;

public class DivideOperation extends Operation {
    private int currentValue;

    public DivideOperation(int currentValue) {
        this.currentValue = currentValue;
    }

    @Override
    public int execute(int value) {
        return value / currentValue;
    }

    @Override
    public int undo(int value) {
        return value * currentValue;
    }

}
