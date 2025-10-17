package app.model;

import java.io.Serializable;

public class CalculationRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    private int op1;
    private int op2;
    private String operator;

    public CalculationRequest(int op1, String operator, int op2) {
        this.op1 = op1;
        this.operator = operator;
        this.op2 = op2;
    }

    public int getOp1() { return op1; }
    public int getOp2() { return op2; }
    public String getOperator() { return operator; }
}

