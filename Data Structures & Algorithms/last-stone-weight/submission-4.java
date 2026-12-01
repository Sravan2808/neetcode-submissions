class Solution {
    public int lastStoneWeight(int[] stones) {
        // PriorityQueue<Integer> pq = new PriorityQueue<>();
        // for(int s:stones) pq.offer(-s);

        // while(pq.size()>1){
        //     int first = pq.poll();
        //     int second = pq.poll();
        //     if(second>first) pq.offer(first-second);
        // }
        // return pq.isEmpty()?0:-pq.peek();

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int s:stones) maxHeap.add(s);

        while(maxHeap.size()>1){
            int first = maxHeap.poll();
            int second = maxHeap.poll();
            maxHeap.offer(first-second);
        }
        return maxHeap.isEmpty()?0:maxHeap.peek();
    }
}
