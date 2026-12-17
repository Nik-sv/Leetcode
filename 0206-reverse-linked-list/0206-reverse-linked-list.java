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
        

        // Intution 

        // Three Pointers...
        // -> prev - previous node
        // -> curr - Current node
        // -> next - Next node

        // prev = null
        // curr = head


        // Algorithm 

        // 1. Initialize prev = null.
        // 2. Initialize prev to head.
        
        // 3. Repeate while curr != null:
        //     -> Store the next node in next.
        //     -> curr.next = prev.
        //     -> Move prev to curr.
        //     -> Move curr to next.

        //4.  Return prev as the new Head.


        // Pseudo code

        // prev = NULL
        // curr = head

        // WHILE curr != NULL

        //    next = curr.next

        //    curr.next = prev

        //    prev = curr

        //    curr = next

        // Return prev.



        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {

            ListNode next = curr.next;

            curr.next = prev;

            prev = curr;

            curr = next;
        }
       
       return prev;

    }
}