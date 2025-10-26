package MSTass3;

import java.util.*;

public class PrimAlgorithm {
    public static MSTResult findMST(List<String> verts, List<Edge> edges) {
        long t0 = System.nanoTime();
        Set<String> visited = new HashSet<>();
        List<Edge> mst = new ArrayList<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        int op = 0, total = 0;
        visited.add(verts.get(0));
        for (Edge e : edges)
            if (e.from.equals(verts.get(0)) || e.to.equals(verts.get(0))) { pq.add(e); op++; }
        while (!pq.isEmpty() && mst.size() < verts.size() - 1) {
            Edge e = pq.poll(); op++;
            String next = visited.contains(e.from) ? e.to : e.from;
            if (visited.contains(next)) continue;
            visited.add(next); mst.add(e); total += e.weight;
            for (Edge ne : edges)
                if ((ne.from.equals(next) && !visited.contains(ne.to)) ||
                        (ne.to.equals(next) && !visited.contains(ne.from))) { pq.add(ne); op++; }
        }
        double t = (System.nanoTime() - t0) / 1_000_000.0;
        return new MSTResult(mst, total, op, t);
    }
}
