package MSTass3;

import java.util.*;

public class KruskalAlgorithm {
    static class DSU {
        Map<String, String> parent = new HashMap<>();
        public DSU(List<String> verts) {
            for (String v : verts) parent.put(v, v);
        }
        String find(String x) {
            if (!parent.get(x).equals(x)) parent.put(x, find(parent.get(x)));
            return parent.get(x);
        }
        boolean union(String a, String b) {
            String pa = find(a), pb = find(b);
            if (pa.equals(pb)) return false;
            parent.put(pa, pb);
            return true;
        }
    }

    public static MSTResult findMST(List<String> verts, List<Edge> edges) {
        long t0 = System.nanoTime();
        List<Edge> all = new ArrayList<>(edges), mst = new ArrayList<>();
        Collections.sort(all);
        DSU dsu = new DSU(verts);
        int cost = 0, op = 0;
        for (Edge e : all) {
            op++;
            if (dsu.union(e.from, e.to)) { mst.add(e); cost += e.weight; }
            if (mst.size() == verts.size() - 1) break;
        }
        double t = (System.nanoTime() - t0) / 1_000_000.0;
        return new MSTResult(mst, cost, op, t);
    }
}
