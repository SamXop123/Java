package DSA.Graphs;

import java.util.*;

public class Djisktra {
    public static int[] ShortestPath(List<List<int[]>> graph, int V, int sc) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1], b[1]));
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[sc] = 0;
        pq.add(new int[]{sc, 0});
        
        while(!pq.isEmpty()) {
            int curr[] = pq.poll();
            int u = curr[0];
            int d = curr[1];

            if (d > dist[u]) continue;

            for (int[] node : graph.get(u)) {
                int v = node[0];
                int weight = node[1];
                int newDist = dist[u]+weight;

                if (newDist < dist[v]) {
                    dist[v] = newDist;
                    pq.add(new int[]{v, newDist});
                }
            }
        }

        return dist;
    }
}
