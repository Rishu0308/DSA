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
    public ListNode swapPairs(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }

        ListNode s = head;
        ListNode e = head;

        int i = 1;

        while(i <= 2){
            if(e == null){
                return head;
            }

            e = e.next;
            i++;
        }

        ListNode newNode = reverse(s, e);

        s.next = swapPairs(e);

        return newNode;
    }

    private ListNode reverse(ListNode s, ListNode e){
        ListNode p = null;
        ListNode cur = s;

        while(cur != e){
            ListNode temp = cur.next;

            cur.next = p;
            p = cur;
            cur = temp;
        }

        return p;
    }
}