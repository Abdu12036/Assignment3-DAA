package com.city.mst.algorithms;

import com.city.mst.model.Edge;
import com.city.mst.model.GraphData;

import java.util.*;

public class KruskalMST {

    public static class Result {
        public List<Edge> mstEdges = new ArrayList<>();
        public long totalCost = 0;
        public long operations = 0;
        public double timeMs = 0.0;
    }

    private static class UnionFind {
        private final Map<String, String> parent = new HashMap<>();
        private final Map<String, Integer> rank = new HashMap<>();
        private long ops = 0;

        public UnionFind(Collection<String> elements) {
            for (String e : elements) {
                parent.put(e, e);
                rank.put(e, 0);
                ops++;
            }
        }

        public String find(String x) {
            ops++;
            if (!parent.get(x).equals(x)) {
                parent.put(x, find(parent.get(x)));
            }
            return parent.get(x);
        }

        public boolean union(String x, String y) {
            String rootX = find(x);
            String rootY = find(y);
            if (rootX.equals(rootY)) {
                ops++;
                return false;
            }

            if (rank.get(rootX) < rank.get(rootY)) {
                parent.put(rootX, rootY);
            } else if (rank.get(rootX) > rank.get(rootY)) {
                parent.put(rootY, rootX);
            } else {
                parent.put(rootY, rootX);
                rank.put(rootX, rank.get(rootX) + 1);
            }
            ops++;
            return true;
        }

        public long getOps() { return ops; }
    }

    public static Result run(GraphData graph) {
        long ops = 0;
        long start = System.nanoTime();

        // Sort edges by weight
        List<Edge> sortedEdges = new ArrayList<>(graph.getEdges());
        sortedEdges.sort(Comparator.comparingInt(Edge::getWeight));
        ops += sortedEdges.size();

        UnionFind uf = new UnionFind(graph.getNodes());
        List<Edge> mst = new ArrayList<>();

        for (Edge e : sortedEdges) {
            ops++;
            if (uf.union(e.getFrom(), e.getTo())) {
                mst.add(e);
                ops++;
                if (mst.size() == graph.getNodes().size() - 1) break;
            }
        }

        long end = System.nanoTime();

        Result res = new Result();
        res.mstEdges = mst;
        long total = 0;
        for (Edge e : mst) total += e.getWeight();
        res.totalCost = total;
        res.operations = ops + uf.getOps();
        res.timeMs = (end - start) / 1_000_000.0;

        return res;
    }
}
