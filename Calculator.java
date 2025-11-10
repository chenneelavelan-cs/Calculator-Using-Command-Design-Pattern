package CalculatorUsingCommandDP;

import java.util.ArrayList;

public class Calculator {
    
    private int value = 0;
    private ArrayList<Operation> undoHistory;
    private ArrayList<Operation> redoHistory; 

    Calculator(int initialValue) {
        this.value = initialValue;
        this.undoHistory = new ArrayList<Operation>();
        this.redoHistory = new ArrayList<Operation>();
    }

    public int getValue() {
        return value;
    }

    public void executeOperation(Operation operation) {
        value = operation.execute(value);
        undoHistory.add(operation);

        if (redoHistory.size() != 0) {
            redoHistory.clear();
        }
    }

    public void undoLastOperation() {
        if (undoHistory.size() == 0) {
            System.out.println("No operations to undo.");
            return;
        }

        Operation lastOperation = undoHistory.remove(undoHistory.size() - 1);
        value = lastOperation.undo(value);

        lastOperation.markAsRedoAction();
        redoHistory.add(lastOperation);
    }

    public void redoLastOperation() {
        if (redoHistory.size() == 0) {
            System.out.println("No Operations to redo.");
            return;
        }

        Operation lastOperation = redoHistory.remove(redoHistory.size() - 1);
        value = lastOperation.execute(value);

        undoHistory.add(lastOperation);
    }

}
