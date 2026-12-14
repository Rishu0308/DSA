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
    public boolean isPalindrome(ListNode head) {
        int size = 0;
        ListNode temp1 = head;

        while(temp1 != null){
            size++;
            temp1 = temp1.next;
        }

        ListNode prev = null;
        ListNode curr = head;

        for(int i = 0; i < size/2; i++){
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }

        if(size % 2 != 0 ){
            curr = curr.next;
        }

        while(prev != null && curr != null){
            if(prev.val != curr.val){
                return false;
            }

            prev = prev.next;
            curr = curr.next;
        }

        return true;
    }
}