
import java.util.*;

class Solution {

    public int[][] validArrangement(int[][] pairs) {

        // Adjacency list
        Map<Integer, Deque<Integer>> graph = new HashMap<>();

        // In-degree and out-degree
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Step 1: Build graph
        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Step 2: Find starting node
        int start = pairs[0][0];

        for (int node : out.keySet()) {

            int outDegree = out.getOrDefault(node, 0);
            int inDegree = in.getOrDefault(node, 0);

            if (outDegree - inDegree == 1) {
                start = node;
                break;
            }
        }

        // Step 3: Hierholzer's algorithm
        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {

            int node = stack.peek();

            if (graph.containsKey(node) &&
                !graph.get(node).isEmpty()) {

                int next = graph.get(node).poll();
                stack.push(next);

            } else {

                path.add(stack.pop());
            }
        }

        // Step 4: Reverse the path
        Collections.reverse(path);

        // Step 5: Convert nodes into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}
