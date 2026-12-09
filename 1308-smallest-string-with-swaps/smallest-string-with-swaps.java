class Solution {
    class DSU {
        int[] p;
        public DSU(int n) {
            p = new int[n];
            for (int i = 0; i < n; i++) p[i] = i;
        }
        public int find(int i) {
            return p[i] == i ? i : (p[i] = find(p[i]));
        }
        public void union(int i, int j) {
            int p1 = find(i), p2 = find(j);
            if (p1 != p2) p[p1] = p2;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);

        // 1. Connect all index pairs in O(M * alpha(N))
        for (List<Integer> pair : pairs) {
            dsu.union(pair.get(0), pair.get(1));
        }

        // 2. Group characters by component root in a min-heap
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);
            map.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }

        // 3. Reconstruct string by polling the smallest char for each position
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);
            sb.append(map.get(root).poll());
        }

        return sb.toString();
    }
}