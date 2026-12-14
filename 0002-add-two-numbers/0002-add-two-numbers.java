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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(-100);
        ListNode curr = dummy;
        ListNode temp1 = l1;
        ListNode temp2 = l2;
        int carry = 0;
        while(temp1!=null || temp2!=null){
            int sum = carry;
            if(temp1!=null) sum+=temp1.val;
            if(temp2!=null) sum+=temp2.val;
            int l = sum%10;
            ListNode newnode = new ListNode(l);
            carry = sum/10;
            curr.next = newnode;
            if(temp1!=null) temp1=temp1.next;
            if(temp2!=null) temp2=temp2.next;
            curr=curr.next;
        }
        if(carry>0){
            ListNode newnode = new ListNode(carry);
            curr.next=newnode;
        }
        return dummy.next;
    }
}