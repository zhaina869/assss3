package MSTass3;

import java.util.List;

public class MSTResult {
    public List<Edge> mstEdges;
    public int totalCost;
    public int operationsCount;
    public double execTimeMs;

    public MSTResult(List<Edge> mstEdges, int totalCost, int operationsCount, double execTimeMs) {
        this.mstEdges = mstEdges;
        this.totalCost = totalCost;
        this.operationsCount = operationsCount;
        this.execTimeMs = execTimeMs;
    }
}

