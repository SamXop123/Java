package DSA.Graphs;

import java.util.*;

class BFSTraversal {
    public ArrayList<Integer> bfsOfGraph(int V, ArrayList<ArrayList<Integer>> graph) {
        ArrayList<Integer> bfs = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        boolean vis[] = new boolean[V];

        q.add(0);
        vis[0] = true;

        while(!q.isEmpty()) {
            int curr = q.poll();
            bfs.add(curr);

            for(Integer i : graph.get(curr)) {
                if(!vis[i]) {
                    vis[i] = true;
                    q.add(i);
                }
            }
        }

        return bfs;
    }
}