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
    public int[] nextLargerNodes(ListNode head) {
        int size = 0;
        ListNode temp = head;
        while(temp!=null){
            temp = temp.next;
            size++;
        }
        temp = head;
        int nge[] = new int[size];
        Arrays.fill(nge,0);
        int idx = 0;
        while(temp!=null && idx<size){
            int curr = temp.val;
            ListNode next = temp.next;
            while(next!=null){
                if(next.val>curr){
                    nge[idx] = next.val;
                    break;
                }
                next = next.next;
            }
            temp = temp.next;
            idx++;
        }
        return nge;
    }
}