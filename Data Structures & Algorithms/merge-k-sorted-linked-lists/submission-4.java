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
        PriorityQueue<ListNode> queue = new PriorityQueue<>((a,b) -> a.val - b.val); // Min heap
        for(ListNode list : lists){
            if (list != null){ 
                queue.add(list);    
            }
        }
        ListNode result = new ListNode(0);
        ListNode temp = result;
        while(!queue.isEmpty()){
            ListNode value = queue.poll();
            if (value.next != null){
                queue.add(value.next);
            }
            temp.next = value;
            temp = temp.next;
        }
        return result.next;
    }
}
