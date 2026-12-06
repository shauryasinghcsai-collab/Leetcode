class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> diff = new HashMap<>();   

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            diff.merge(p[0], 1, Integer::sum);  
            diff.merge(p[1], -1, Integer::sum);  
        }

        int start = pairs[0][0];               
        for (Map.Entry<Integer, Integer> e : diff.entrySet()) {
            if (e.getValue() == 1) { start = e.getKey(); break; }
        }

        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int u = stack.peek();
            Deque<Integer> next = graph.get(u);
            if (next != null && !next.isEmpty()) {
                stack.push(next.poll());        
            } else {
                path.add(stack.pop());           
            }
        }
        Collections.reverse(path);              

        int n = pairs.length;
        int[][] res = new int[n][2];
        for (int i = 0; i < n; i++) {
            res[i][0] = path.get(i);
            res[i][1] = path.get(i + 1);
        }
        return res;
    }
}