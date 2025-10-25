package com.city.mst.io;

import com.city.mst.model.InputJson;
import com.city.mst.model.GraphData;
import com.city.mst.model.Edge;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class GraphLoader {

    public static InputJson loadFromFile(String path) throws IOException {
        String json = Files.readString(Paths.get(path));

        // --- Very simple manual parsing for the known structure ---
        // It assumes the input strictly follows the given template.
        InputJson input = new InputJson();
        List<GraphData> graphs = new ArrayList<>();

        // Split by occurrences of "id":
        String[] parts = json.split("\\{\\s*\\\"id\\\"");
        for (String part : parts) {
            if (!part.contains("nodes")) continue;

            // Extract id
            String idStr = part.substring(0, part.indexOf(',')).replaceAll("[^0-9]", "");
            int id = Integer.parseInt(idStr.trim());

            // Extract node names
            int startNodes = part.indexOf("[", part.indexOf("\"nodes\""));
            int endNodes = part.indexOf("]", startNodes);
            String[] nodesArr = part.substring(startNodes + 1, endNodes).replaceAll("[\"\\s]", "").split(",");
            List<String> nodes = Arrays.asList(nodesArr);

            // Extract edges
            List<Edge> edges = new ArrayList<>();
            String[] edgeParts = part.split("\\{\\s*\\\"from\\\"");
            for (String e : edgeParts) {
                if (!e.contains("to")) continue;
                try {
                    String from = e.substring(0, e.indexOf(',')).replaceAll("[^A-Z]", "");
                    String to = e.substring(e.indexOf("\"to\"") + 4, e.indexOf(',', e.indexOf("\"to\""))).replaceAll("[^A-Z]", "");
                    String wStr = e.substring(e.indexOf("\"weight\"") + 8).replaceAll("[^0-9]", "");
                    int w = Integer.parseInt(wStr);
                    edges.add(new Edge(from, to, w));
                } catch (Exception ex) {
                    // ignore badly parsed edges
                }
            }

            GraphData g = new GraphData();
            g.setId(id);
            g.setNodes(nodes);
            g.setEdges(edges);
            graphs.add(g);
        }

        input.setGraphs(graphs);
        return input;
    }
}
