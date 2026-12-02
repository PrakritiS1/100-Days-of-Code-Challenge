
import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        // Create graph
        List<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Add edges
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            graph[a].add(b);
            graph[b].add(a);
        }

        boolean[] visited = new boolean[n];

        char[] result = s.toCharArray();

        // Find connected components
        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                List<Integer> indices = new ArrayList<>();
                List<Character> chars = new ArrayList<>();

                dfs(i, graph, visited, indices, chars, result);

                // Sort characters
                Collections.sort(indices);
                Collections.sort(chars);

                // Put smallest characters at smallest indices
                for (int j = 0; j < indices.size(); j++) {
                    result[indices.get(j)] = chars.get(j);
                }
            }
        }

        return new String(result);
    }

    private void dfs(int node, List<Integer>[] graph,
                     boolean[] visited,
                     List<Integer> indices,
                     List<Character> chars,
                     char[] s) {

        visited[node] = true;

        indices.add(node);
        chars.add(s[node]);

        for (int neighbor : graph[node]) {

            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited,
                    indices, chars, s);
            }
        }
    }
}
