package utils;

import com.google.gson.*;
import java.io.FileReader;
import java.io.IOException;

public class GraphLoader {

    public static Graph loadFromJson(String path) {
        try (FileReader reader = new FileReader(path)) {
            JsonObject obj = JsonParser.parseReader(reader).getAsJsonObject();
            int n = obj.get("n").getAsInt();
            boolean directed = obj.get("directed").getAsBoolean();

            Graph graph = new Graph(n, directed);

            JsonArray edges = obj.getAsJsonArray("edges");
            for (JsonElement e : edges) {
                JsonObject edge = e.getAsJsonObject();
                int u = edge.get("u").getAsInt();
                int v = edge.get("v").getAsInt();
                int w = edge.get("w").getAsInt();
                graph.addEdge(u, v, w);
            }

            return graph;
        } catch (IOException e) {
            throw new RuntimeException("Error loading graph: " + e.getMessage());
        }
    }
}
