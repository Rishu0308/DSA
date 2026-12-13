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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists == null || lists.length == 0){
            return null;
        }

        ListNode result = lists[0];

        for(int i = 1; i < lists.length; i++){
            result = merge(result, lists[i]);
        }

        return result;
    }

    private ListNode merge(ListNode L1, ListNode L2){
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while(L1 != null && L2 != null){

            if(L1.val <= L2.val){
                curr.next = L1;
                L1 = L1.next;
            }
            else{
                curr.next = L2;
                L2 = L2.next;
            }

            curr = curr.next;
        }

        if(L1 != null){
            curr.next = L1;
        }

        if(L2 != null){
            curr.next = L2;
        }

        return dummy.next;
    }
}
