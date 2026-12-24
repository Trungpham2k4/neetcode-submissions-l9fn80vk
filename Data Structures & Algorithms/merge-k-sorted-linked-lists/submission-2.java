/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<Integer> queue = new PriorityQueue<>((a,b) -> a - b); // Min heap
        for(ListNode list : lists){
            ListNode temp = list;
            while(temp != null){
                queue.add(temp.val);
                temp = temp.next;
            }
        }
        ListNode result = new ListNode(0);
        ListNode temp = result;
        while(!queue.isEmpty()){
            temp.next = new ListNode(queue.poll());
            temp = temp.next;
        }
        return result.next;
    }
}
