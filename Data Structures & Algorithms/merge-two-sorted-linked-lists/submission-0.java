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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode l1 = list1; //ptr for list 1
        ListNode l2 = list2; //ptr for list 2
        ListNode dummy = new ListNode(); //necessary so we can iterate for current
        ListNode current = dummy; //current node pointer creation

        

        while(l1 != null && l2 != null) {

            
            if(l1.val <= l2.val) { //if they are equal doesnt matter so we do this
                current.next = l1; //this is the next value we got for new nodes
                l1 = l1.next; //move up in l1 list
                current = current.next; //go to the next so we can give the next value
            }
            
            else {
                current.next = l2;
                l2 = l2.next;
                current = current.next;

            }


        }
        //if theres leftover nodes in one of the lists we reference one of them at the end
        if(l1 != null) {

            current.next = l1;
        }

        if(l2 != null) {
            current.next = l2;
        }
        //we can remove our dummy node by making dummy equal to dummy.next since dummy was referencing current when it started so dummy is at the beginning

        return dummy.next;


    }




}