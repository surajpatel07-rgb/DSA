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
    public ListNode[] splitListToParts(ListNode head, int k) {
        int n = 0;
        ListNode curr = head;
        while( curr != null){
           n++;
            curr = curr.next;
        }
        // calculating part size
        int size = n/k;
        int extra = n % k;
        // ans array bnao
        ListNode[] ans = new ListNode[k];
        curr = head;
        // parts mai baato jaie 10/3 -> 3,3,4 
        for(int i = 0; i < k; i++){
            ans[i] = curr;
            int sizee = size;
            if( i < extra){
                sizee++;
            }
            for(int j = 1; j < sizee; j++){
                curr = curr.next;
            }
             // Disconnect current part
            if (curr != null) {
                ListNode next = curr.next;

                curr.next = null;

                curr = next;
            }
        }

        return ans;
        }
    }
