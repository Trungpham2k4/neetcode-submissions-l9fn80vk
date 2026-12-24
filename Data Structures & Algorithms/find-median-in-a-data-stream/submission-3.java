class MedianFinder {

    private final PriorityQueue<Integer> maxHeap;
    private final PriorityQueue<Integer> minHeap;

    public MedianFinder() {
        maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        minHeap = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        if(maxHeap.isEmpty()){
            maxHeap.add(num);
        }else if (minHeap.isEmpty()){
            if(num < maxHeap.peek()){
                minHeap.add(maxHeap.poll());
                maxHeap.add(num);
            }else{
                minHeap.add(num);
            }
        }else if (maxHeap.size() == minHeap.size()){
            if ((num >= maxHeap.peek() && num <= minHeap.peek()) || num < maxHeap.peek()){
                maxHeap.add(num);
            }else if (num > minHeap.peek()){
                maxHeap.add(minHeap.poll());
                minHeap.add(num);
            }
        }else if (maxHeap.size() - minHeap.size() == 1){
            if ((num >= maxHeap.peek() && num <= minHeap.peek()) || num < maxHeap.peek()){
                minHeap.add(maxHeap.poll());
                maxHeap.add(num);
            }else if (num > minHeap.peek()){
                minHeap.add(num);
            }
        }
    }
    
    public double findMedian() {
        if((minHeap.size() + maxHeap.size()) % 2 != 0){
            return maxHeap.peek();
        }
        return (minHeap.peek() + maxHeap.peek()) / 2.0;
    }
}
