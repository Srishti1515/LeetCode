class Solution {
   int[] parent;

    void init(int n) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    boolean union(int u, int v) {
        int pu = find(u);
        int pv = find(v);

        if (pu == pv) {
            return false;
        }

        parent[pu] = pv;
        return true;
    }

    int kruskal(int n, int[][] edges, int skip, int force) {
        init(n);

        int cost = 0;
        int count = 0;

        if (force != -1) {
            int[] e = edges[force];
            union(e[0], e[1]);
            cost += e[2];
            count++;
        }

        for (int i = 0; i < edges.length; i++) {

            if (i == skip || i == force) {
                continue;
            }

            int[] e = edges[i];

            if (union(e[0], e[1])) {
                cost += e[2];
                count++;

                if (count == n - 1) {
                    break;
                }
            }
        }

        return count == n - 1 ? cost : Integer.MAX_VALUE;
    }

    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {

        int m = edges.length;

        int[][] arr = new int[m][4];

        for (int i = 0; i < m; i++) {
            arr[i][0] = edges[i][0];
            arr[i][1] = edges[i][1];
            arr[i][2] = edges[i][2];
            arr[i][3] = i;
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(a[2], b[2]));

        int[][] sorted = new int[m][3];
        int[] originalIndex = new int[m];

        for (int i = 0; i < m; i++) {
            sorted[i][0] = arr[i][0];
            sorted[i][1] = arr[i][1];
            sorted[i][2] = arr[i][2];
            originalIndex[i] = arr[i][3];
        }

        int mstCost = kruskal(n, sorted, -1, -1);

        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudo = new ArrayList<>();

        for (int i = 0; i < m; i++) {

            int withoutEdge = kruskal(n, sorted, i, -1);

            if (withoutEdge > mstCost) {
                critical.add(originalIndex[i]);
            } else {

                int withEdge = kruskal(n, sorted, -1, i);

                if (withEdge == mstCost) {
                    pseudo.add(originalIndex[i]);
                }
            }
        }

        List<List<Integer>> result = new ArrayList<>();

        result.add(critical);
        result.add(pseudo);

        return result;
    }
}