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
    public ListNode reverseList(ListNode head) {
        
        ListNode prev = null;
        ListNode curr = head;

        while(curr != null) {
            ListNode next = curr.next; //references the entire rest
            curr.next = prev; //changes the order around
            prev = curr; //moves curr forward since we are done
            curr = next; //moves curr to next since we are done
        }
        return prev; //returns the prev value at the end

    }
}
