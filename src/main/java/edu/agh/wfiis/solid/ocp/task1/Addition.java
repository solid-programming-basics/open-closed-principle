package edu.agh.wfiis.solid.ocp.task1;

public class Addition implements Operation{

    @Override
    public Number calculate(int val1, int val2) {
        return val1 + val2;
    }
}
