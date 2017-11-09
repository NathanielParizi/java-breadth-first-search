import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class BreadthFirstSearch {
    static final class Node {
        final int value;
        final Node left;
        final Node right;

        Node(int value, Node left, Node right) {
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    static List<List<Integer>> levels(Node root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> level = new ArrayList<>(levelSize);
            for (int i = 0; i < levelSize; i++) {
                Node node = queue.remove();
                level.add(node.value);
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
            result.add(level);
        }
        return result;
    }

    static int[] shortestDistances(int[][] neighbors, int... sources) {
        int[] distance = new int[neighbors.length];
        Arrays.fill(distance, -1);
        Queue<Integer> queue = new ArrayDeque<>();
        for (int source : sources) {
            if (distance[source] == -1) {
                distance[source] = 0;
                queue.add(source);
            }
        }
        while (!queue.isEmpty()) {
            int vertex = queue.remove();
            for (int next : neighbors[vertex]) {
                if (distance[next] == -1) {
                    distance[next] = distance[vertex] + 1;
                    queue.add(next);
                }
            }
        }
        return distance;
    }

    public static void main(String[] args) {
        Node tree = new Node(2, new Node(1, null, null), new Node(3, null, null));
        System.out.println(levels(tree));
        int[][] graph = {{1}, {0, 2}, {1, 3}, {2}, {}};
        System.out.println(Arrays.toString(shortestDistances(graph, 0, 3)));
    }
}
