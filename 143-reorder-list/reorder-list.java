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
    public void reorderList(ListNode head) {
        if( head == null || head.next == null){
            return ;
        }
        // find the middle
        ListNode slow = head;
        ListNode fast = head;
        while( fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
}
// now reverse kr rhe hai other half of ll
        ListNode prev = null;
        ListNode curr = slow.next;
        slow.next = null; 
        while( curr != null){
            ListNode forw = curr.next;
            curr.next  = prev;
            prev = curr;
            curr = forw;
        }
        // arrange hogya hai ab bus links rearrange krne hai
        ListNode first = head;
        ListNode sec = prev;
        while( sec != null){
            ListNode firstnext = first.next;
            ListNode secnext = sec.next;
           first.next = sec;
           sec.next = firstnext;
           first = firstnext;
           sec = secnext;

        }
       
 }
}