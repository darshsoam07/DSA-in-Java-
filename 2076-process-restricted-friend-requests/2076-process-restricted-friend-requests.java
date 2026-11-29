class Solution {
    private int[] parent;

    private int find(int i) {
        if (parent[i] == i) {
            return i;
        }
        return parent[i] = find(parent[i]);
    }

    private void union(int i, int j) {
        int rootI = find(i);
        int rootJ = find(j);
        if (rootI != rootJ) {
            parent[rootI] = rootJ;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int m = requests.length;
        boolean[] res = new boolean[m];

        for (int j = 0; j < m; j++) {
            int u = requests[j][0];
            int v = requests[j][1];

            int rootU = find(u);
            int rootV = find(v);

            if (rootU == rootV) {
                res[j] = true;
                continue;
            }

            boolean ok = true;
            for (int[] r : restrictions) {
                int rx = find(r[0]);
                int ry = find(r[1]);

                if ((rx == rootU && ry == rootV) || (rx == rootV && ry == rootU)) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                union(u, v);
                res[j] = true;
            } else {
                res[j] = false;
            }
        }

        return res;
    }
}