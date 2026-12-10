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
    public ListNode rev(ListNode head){
        if(head == null || head.next == null) return null;
        ListNode newHead = rev(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }
    public ListNode find(ListNode head, int k){
        for(int i = 0; i<k-1; i++){
            if(head != null) head = head.next;
            else return null;
        }
        return head;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        ListNode prev = null;
        while(temp != null){
            ListNode kth = find(temp,k);
            if(kth == null){
               if(temp != head) prev.next = temp;
                break;
            }
            ListNode nextNode = kth.next;
            kth.next = null;
            rev(temp);
            if(temp == head){
                 head = kth;
            }
            else{
                prev.next = kth;
            }
            prev = temp;
            temp = nextNode;
        }
        return head;
    }
}