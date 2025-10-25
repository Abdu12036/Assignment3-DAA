package com.city.mst.algorithms;

import com.city.mst.model.Edge;
import com.city.mst.model.GraphData;

import java.util.*;

public class PrimMST {
    public static class Result {
        public List<Edge> mstEdges = new ArrayList<>();
        public long totalCost = 0;
        public long operations = 0;
        public double timeMs = 0.0;
    }

    public static Result run(GraphData graph) {
        long ops = 0;
        long start = System.nanoTime();

        Map<String, List<Edge>> adj = new HashMap<>();
        for (String n : graph.getNodes()) adj.put(n, new ArrayList<>());
        for (Edge e : graph.getEdges()) {
            adj.get(e.getFrom()).add(new Edge(e.getFrom(), e.getTo(), e.getWeight()));
            adj.get(e.getTo()).add(new Edge(e.getTo(), e.getFrom(), e.getWeight()));
            ops += 2; // building adjacency
        }

        String startNode = graph.getNodes().get(0);
        Set<String> visited = new HashSet<>();
        visited.add(startNode);

        // Min-heap: (weight, from, to)
        PriorityQueue<int[]> heap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        // We'll store mapping from node ids to strings separately
        Map<String, Integer> nodeIndex = new HashMap<>();
        Map<Integer, String> indexNode = new HashMap<>();
        int idx = 0;
        for (String n : graph.getNodes()) { nodeIndex.put(n, idx); indexNode.put(idx, n); idx++; }

        for (Edge e : adj.get(startNode)) {
            heap.offer(new int[]{e.getWeight(), nodeIndex.get(e.getFrom()), nodeIndex.get(e.getTo())});
            ops++;
        }

        List<Edge> mst = new ArrayList<>();

        while (!heap.isEmpty() && visited.size() < graph.getNodes().size()) {
            int[] top = heap.poll();
            ops++;
            int w = top[0];
            String from = indexNode.get(top[1]);
            String to = indexNode.get(top[2]);
            if (visited.contains(to)) {
                ops++;
                continue;
            }
            // take this edge
            visited.add(to);
            mst.add(new Edge(from, to, w));
            ops++;
            for (Edge e : adj.get(to)) {
                if (!visited.contains(e.getTo())) {
                    heap.offer(new int[]{e.getWeight(), nodeIndex.get(e.getFrom()), nodeIndex.get(e.getTo())});
                    ops++;
                } else {
                    ops++;
                }
            }
        }

        long end = System.nanoTime();
        PrimMST.Result res = new PrimMST.Result();
        res.mstEdges = mst;
        long total = 0;
        for (Edge e : mst) total += e.getWeight();
        res.totalCost = total;
        res.operations = ops;
        res.timeMs = (end - start) / 1_000_000.0;
        return res;
    }
}
