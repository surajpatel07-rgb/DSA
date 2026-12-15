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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        if( head == null){
            return new int[]{-1,-1};
        }
        List<Integer> point = new ArrayList<>();
        ListNode prev = head;
        ListNode curr = head.next;
        int i =1;
        while( curr != null && curr.next != null){
            // this is for maxii
            if( curr.val > prev.val && curr.val > curr.next.val){
                point.add(i);
            }
            // this is for minii 
            if( curr.val < prev.val && curr.val < curr.next.val){
                point.add(i);
            }
            curr = curr.next;
            i++;
            prev = prev.next;
        }
        if( point.size()  < 2){
            return new int[]{-1,-1};
        }
        // now list is ready just have to find max and min
        int mindist = Integer.MAX_VALUE;
        for( int j = 1; j < point.size(); j++){
          mindist = Math.min(mindist,point.get(j) - point.get(j-1));
        }
        int maxdist = point.get(point.size() - 1 ) - point.get(0);
        return new int[]{mindist,maxdist};

    }
}