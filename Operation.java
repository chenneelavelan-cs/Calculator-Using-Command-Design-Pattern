package CalculatorUsingCommandDP;

public abstract class Operation {

    private boolean isRedoAction = false;

    abstract int execute(int value);
    abstract int undo(int value);

    public boolean isRedoAction() {
        return isRedoAction;
    }

    public void markAsRedoAction() {
        isRedoAction = true;
    }
}
