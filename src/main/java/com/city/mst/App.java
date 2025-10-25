package com.city.mst;

import com.city.mst.io.GraphLoader;
import com.city.mst.model.GraphData;
import com.city.mst.model.InputJson;
import com.city.mst.algorithms.PrimMST;
import com.city.mst.model.Edge;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class App {
    public static void main(String[] args) throws IOException {
        String inputPath = "ass_3_input.json";
        if (args.length > 0) inputPath = args[0];

        InputJson input = GraphLoader.loadFromFile(inputPath);
        List<GraphData> graphs = input.getGraphs();

        StringBuilder output = new StringBuilder();
        output.append("{\n  \"results\": [\n");

        for (int i = 0; i < graphs.size(); i++) {
            GraphData g = graphs.get(i);
            System.out.println("Processing graph id=" + g.getId());

            PrimMST.Result r = PrimMST.run(g);

            output.append("    {\n");
            output.append("      \"graph_id\": ").append(g.getId()).append(",\n");
            output.append("      \"input_stats\": {\n");
            output.append("        \"vertices\": ").append(g.getNodes().size()).append(",\n");
            output.append("        \"edges\": ").append(g.getEdges().size()).append("\n");
            output.append("      },\n");

            output.append("      \"prim\": {\n");
            output.append("        \"mst_edges\": [\n");
            for (int j = 0; j < r.mstEdges.size(); j++) {
                Edge e = r.mstEdges.get(j);
                output.append("          {\"from\": \"").append(e.getFrom())
                        .append("\", \"to\": \"").append(e.getTo())
                        .append("\", \"weight\": ").append(e.getWeight()).append("}");
                if (j < r.mstEdges.size() - 1) output.append(",");
                output.append("\n");
            }
            output.append("        ],\n");
            output.append("        \"total_cost\": ").append(r.totalCost).append(",\n");
            output.append("        \"operations_count\": ").append(r.operations).append(",\n");
            output.append("        \"execution_time_ms\": ")
                    .append(String.format(Locale.US,"\"%.2f\"", r.timeMs)).append("\n");
                            output.append("      }\n");
            output.append("    }");
            if (i < graphs.size() - 1) output.append(",");
            output.append("\n");
        }

        output.append("  ]\n}");
        try (FileWriter fw = new FileWriter("prim_output.json")) {
            fw.write(output.toString());
        }

        System.out.println("✅ Saved prim_output.json");
    }
}
