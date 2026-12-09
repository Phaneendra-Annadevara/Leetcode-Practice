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
    public ListNode[] splitListToParts(ListNode head, int k) {
        int size = 0;
        ListNode temp = head;
        while(temp!=null){
            temp = temp.next;
            size++;
        }
        temp = head;
        int step = size/k;
        int remainder = size%k;
        ListNode ans[] = new ListNode[k];
        for(int i=0;i<k;i++){
            int currentSize = step;
            if(i<remainder){
                currentSize++;
            }
            ans[i] = temp;
            for(int j=0;j<currentSize-1;j++){
                temp = temp.next;
            }
            if(temp!=null){
                ListNode next = temp.next;
                temp.next = null;
                temp = next;
            }
        }
        return ans;
    }
}