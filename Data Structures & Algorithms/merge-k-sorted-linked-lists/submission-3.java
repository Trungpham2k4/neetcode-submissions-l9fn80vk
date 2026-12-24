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
        List<Integer> list = new ArrayList<>();
        for(ListNode l : lists){
            ListNode temp = l;
            while (temp != null){
                list.add(temp.val);
                temp = temp.next;
            }
        }
        Collections.sort(list);
        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;
        for(int num : list){
            temp.next = new ListNode(num);
            temp = temp.next;
        }
        return dummy.next;
    }
}
