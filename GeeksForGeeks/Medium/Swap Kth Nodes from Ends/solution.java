/*
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/
class Solution {
    public Node swapKth(Node head, int k) {
        // code here
        Node slow = head;
        Node fast = head;
        Node tem = head;
        int length = 0;
        while(tem != null){
            tem = tem.next;
            length++;
        }
        if(k > length){
            return head;
        }
        for(int i = 1; i<=k; i++){
            fast = fast.next;
        }
        while(fast != null){
            slow = slow.next;
            fast = fast.next;
        }
        fast = head;
        for(int i = 1; i<=k-1; i++){
            fast = fast.next;
        }
        int temp = fast.data;
        fast.data = slow.data;
        slow.data = temp;
        return head;
    }
}
