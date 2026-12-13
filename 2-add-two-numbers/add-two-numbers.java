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
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        int carry = 0;
        while(l1!=null && l2!=null){
            if(carry == 0){
                int sum = l1.val + l2.val;
                int digit = sum %10;
                carry = sum/10;
                tail.next = new ListNode(digit);
                tail = tail.next;

            }
            else{
                int sum = l1.val + l2.val+carry;
                int digit = sum %10;
                carry = sum/10;
                tail.next = new ListNode(digit);
                tail = tail.next;
                
            }
            l1 = l1.next;
            l2 = l2.next;
            
        }
        while(l1!=null || l2!=null){
        if(l1 != null){
            int sum =  l1.val + carry;
            int digit = sum %10;
            carry = sum/10;
            tail.next = new ListNode(digit);
            tail = tail.next;
            l1 = l1.next;

        }
        else if(l2 != null){
            int sum =  l2.val + carry;
            int digit = sum %10;
            carry = sum/10;
            tail.next = new ListNode(digit);
            tail = tail.next;
            l2 = l2.next;

        }
      
        }
        if(carry!=0){
            tail .next = new ListNode(carry);
            tail = tail.next;
        }
        return dummy.next;
        
    }
}