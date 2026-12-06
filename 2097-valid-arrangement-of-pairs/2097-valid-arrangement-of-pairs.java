
import java.util.*;

class Solution {

    Map<Integer, Deque<Integer>> graph = new HashMap<>();
    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Build directed graph
        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(
                u, k -> new ArrayDeque<>()
            ).add(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : graph.keySet()) {

            if (out.getOrDefault(node, 0)
                - in.getOrDefault(node, 0) == 1) {

                start = node;
                break;
            }
        }

        // Hierholzer's Algorithm
        dfs(start);

        Collections.reverse(path);

        // Build answer
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    void dfs(int node) {

        Deque<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {

            int next = edges.pollLast();

            dfs(next);
        }

        path.add(node);
    }
}
