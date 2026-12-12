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
    public ListNode partition(ListNode head, int x) {
        ListNode smallhead = new ListNode(-1);
        ListNode smalltail = smallhead;
         ListNode largehead = new ListNode(-1);
          ListNode largetail = largehead;
          ListNode curr = head;
          while( curr != null){
             if( curr.val < x){
                smalltail.next = curr;
                smalltail = smalltail.next;
             }
             else{
                largetail.next  = curr;
                largetail = largetail.next;
             }
             curr = curr.next;
          }
          largetail.next = null;
          smalltail.next = largehead.next;
          return smallhead.next;

    }
}