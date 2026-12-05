package DSA.Graphs;

import java.util.ArrayList;

public class DFSTraversal {

    public static void dfs(int node, ArrayList<ArrayList<Integer>> graph, 
                           int V, boolean vis[], ArrayList<Integer> ans) 
    {
        ans.add(node);
        vis[node] = true;

        for(int curr : graph.get(node)) {
            if(!vis[curr]) {
                dfs(curr, graph, V, vis, ans);
            }
        }
    }

    public ArrayList<Integer> dfsOfGraph(int V, ArrayList<ArrayList<Integer>> graph) {
        boolean vis[] = new boolean[V];
        ArrayList<Integer> ans = new ArrayList<>();

        dfs(0, graph, V, vis, ans);

        return ans;
    }
}
