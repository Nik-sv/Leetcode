class Solution {
    public int countPaths(int n, int[][] roads) {

        int MOD = 1_000_000_007;
        
       List<List<long[]>> graph = new ArrayList<>();

       for(int i = 0; i < n; i++) {
          graph.add(new ArrayList<>());
       }


       for (int[] road : roads) {

           int u = road[0];
           int v = road[1];
           int time = road[2];


           graph.get(u).add(new long[]{v,time});
           graph.get(v).add(new long[]{u,time});
       }


       long[] dist = new long[n];
       long[] ways = new long[n];


     Arrays.fill(dist, Long.MAX_VALUE);


       dist[0] = 0;
       ways[0] = 1;


       PriorityQueue<long[]> pq = new  PriorityQueue<>(
        (a,b)  -> Long.compare(a[0],b[0])
       );




       pq.offer(new long[]{0,0});




       while (!pq.isEmpty()) {

          long[] current = pq.poll();


          long d = current[0];
          int node = (int) current[1];


          if (d > dist[node]) continue;

          for (long[] edge: graph.get(node)) {

                int next = (int) edge[0];
                long weight = edge[1];


                long newDist = d + weight;


                if (newDist < dist[next]) {

                    dist[next] = newDist;
                    ways[next] = ways[node];

                    pq.offer(new long[] {newDist, next});
                } else if (newDist == dist[next]) {

                    ways[next] = (ways[next] + ways[node])  % MOD;
                }
          }


       }

       return (int) ways[n-1];


    }
}