package CalculatorUsingCommandDP;

public class MultiplyOperation extends Operation {
    private int currentValue;

    public MultiplyOperation(int currentValue) {
        this.currentValue = currentValue;
    }

    @Override
    public int execute(int value) {
        return value * currentValue;
    }

    @Override
    public int undo(int value) {
        return value / currentValue;
    }
    
}
