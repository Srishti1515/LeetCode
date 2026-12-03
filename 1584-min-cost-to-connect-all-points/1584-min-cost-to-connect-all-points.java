class Solution {
    public int minCostConnectPoints(int[][] points) {
         int n = points.length;
        boolean[] visited = new boolean[n];
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );
        pq.add(new int[]{0, 0});
        int sum = 0;
        int count = 0;
        while (!pq.isEmpty() && count < n) {
            int[] curr = pq.poll();
            int u = curr[0];
            int w = curr[1];
            if (visited[u]) {
                continue;
            }
            visited[u] = true;
            sum += w;
            count++;
            for (int v = 0; v < n; v++) {
                if (!visited[v]) {
                    int cost = Math.abs(points[u][0] - points[v][0])
                             + Math.abs(points[u][1] - points[v][1]);
                    pq.add(new int[]{v, cost});
                }
            }
        }
        return sum;
    }
}