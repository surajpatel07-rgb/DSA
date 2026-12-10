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
    public ListNode swapNodes(ListNode head, int k) {
        // calculate len of the linked list
        int c = 0; 
        ListNode curr = head;
        while( curr != null){
          c++;
          curr = curr.next;
        } 

        // find kth node frrom starrtjn
        ListNode first = head;
        for(int i = 1 ; i < k; i++ ){
            first = first.next;
        }
        // find kth fro end 
        ListNode sec = head;
        for( int i = 1; i < c - k + 1; i++){
            sec = sec.next;
        }
        // swap them
        int temp = first.val;
        first.val = sec.val;
        sec.val = temp;
         return head;

    }
}