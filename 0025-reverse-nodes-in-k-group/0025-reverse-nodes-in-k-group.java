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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(k == 1 || head == null || head.next == null){
            return head;
        }

        ListNode s = head;
        ListNode e = head;

        int i = 1;

        while(i<=k){
            if(e == null){
                return head;
            }

            e = e.next;
            i++;
        }

        ListNode newNode = reverse(s, e);

        s.next = reverseKGroup(e, k);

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