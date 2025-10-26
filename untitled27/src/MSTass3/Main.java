package MSTass3;

import java.util.*;
import java.io.*;

public class Main {
    public static class GraphData {
        public int id;
        public List<String> nodes = new ArrayList<>();
        public List<Edge> edges = new ArrayList<>();
    }

    public static List<GraphData> loadGraphs(String filename) {
        List<GraphData> graphs = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            StringBuilder sb = new StringBuilder(); String line;
            while ((line = br.readLine()) != null) sb.append(line.trim());
            br.close();
            String json = sb.toString();
            int l = json.indexOf('[');
            int r = json.lastIndexOf(']');
            if (l == -1 || r == -1 || r <= l) return graphs;
            String arr = json.substring(l + 1, r);
            for (String g : arr.split("\\},\\s*\\{")) {
                if (!g.contains("id")) continue;
                GraphData gd = new GraphData();
                String idStr = g.split("\"id\"\\s*:\\s*")[1].split("[,}]")[0].replaceAll("[^\\d]", "");
                gd.id = Integer.parseInt(idStr);
                String nstr = g.split("\"nodes\"\\s*:\\s*\\[")[1].split("]")[0];
                for (String v : nstr.replace("\"", "").split(",")) if (!v.trim().isEmpty()) gd.nodes.add(v.trim());
                String edgesBlock = g.split("\"edges\"\\s*:\\s*\\[")[1].split("]")[0];
                for (String e : edgesBlock.split("\\{")) {
                    if (!e.contains("from")) continue;
                    String from = e.split("\"from\"\\s*:\\s*\"")[1].split("\"")[0];
                    String to = e.split("\"to\"\\s*:\\s*\"")[1].split("\"")[0];
                    int w = Integer.parseInt(e.split("\"weight\"\\s*:\\s*")[1].split("[,}]")[0].replaceAll("[^\\d]", ""));
                    gd.edges.add(new Edge(from, to, w));
                }
                graphs.add(gd);
            }
        } catch (Exception e) {
        }
        return graphs;
    }

    public static void main(String[] args) throws Exception {
        List<GraphData> graphs = loadGraphs("input.json");
        PrintWriter out = new PrintWriter("output.json");
        out.println("{\n  \"results\": [");
        if (graphs.isEmpty()) {
            out.println("  ]\n}");
            out.close();
            System.out.println("DONE. Empty input, check output.json!");
            return;
        }
        List<MSTResult> prims = new ArrayList<>(), kruskals = new ArrayList<>();
        for (GraphData g : graphs) {
            prims.add(PrimAlgorithm.findMST(g.nodes, g.edges));
            kruskals.add(KruskalAlgorithm.findMST(g.nodes, g.edges));
        }
        for (int idx = 0; idx < graphs.size(); idx++) {
            GraphData g = graphs.get(idx);
            MSTResult rprim = prims.get(idx), rkr = kruskals.get(idx);
            out.println("    {");
            out.println("      \"graph_id\": " + g.id + ",");
            out.println("      \"input_stats\": { \"vertices\": " + g.nodes.size() + ", \"edges\": " + g.edges.size() + " },");
            out.println("      \"prim\": {");
            out.println("        \"mst_edges\": [");
            for (int j = 0; j < rprim.mstEdges.size(); j++) {
                Edge e = rprim.mstEdges.get(j);
                out.print("          {\"from\": \"" + e.from + "\", \"to\": \"" + e.to + "\", \"weight\": " + e.weight + "}");
                if (j < rprim.mstEdges.size() - 1) out.println(",");
                else out.println();
            }
            out.println("        ],");
            out.println("        \"total_cost\": " + rprim.totalCost + ",");
            out.println("        \"operations_count\": " + rprim.operationsCount + ",");
            out.printf("        \"execution_time_ms\": %.2f\n", rprim.execTimeMs);
            out.println("      },");
            out.println("      \"kruskal\": {");
            out.println("        \"mst_edges\": [");
            for (int j = 0; j < rkr.mstEdges.size(); j++) {
                Edge e = rkr.mstEdges.get(j);
                out.print("          {\"from\": \"" + e.from + "\", \"to\": \"" + e.to + "\", \"weight\": " + e.weight + "}");
                if (j < rkr.mstEdges.size() - 1) out.println(",");
                else out.println();
            }
            out.println("        ],");
            out.println("        \"total_cost\": " + rkr.totalCost + ",");
            out.println("        \"operations_count\": " + rkr.operationsCount + ",");
            out.printf("        \"execution_time_ms\": %.2f\n", rkr.execTimeMs);
            out.println("      }");
            if (idx < graphs.size() - 1) out.println("    },");
            else out.println("    }");
        }
        out.println("  ]\n}");
        out.close();
        System.out.println("DONE. Check output.json!");
    }
}
