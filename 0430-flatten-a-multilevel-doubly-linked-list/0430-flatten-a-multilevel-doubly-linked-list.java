/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        Node temp = head;

        while(temp !=  null){
            if(temp.child != null){
                Node fwd = temp.next;
                Node childTrail = temp.child;

                while(childTrail.next != null){
                    childTrail = childTrail.next;
                }

                temp.next = temp.child;
                temp.child.prev = temp;
                temp.child = null;

                childTrail.next = fwd;

                if(fwd != null){
                    fwd.prev = childTrail;
                }

                temp = temp.next;
            }
            else{
                temp = temp.next;
            }
        }
        return head;
    }
}