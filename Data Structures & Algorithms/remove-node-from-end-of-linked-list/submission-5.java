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
    public ListNode removeNthFromEnd(ListNode head, int n) {

ListNode first=head;
int i=0;
while(first!=null){
    first=first.next;
    i++;
    if(i==n)
    break;
}
ListNode second=head;
while(first!=null && first.next!=null){
    first=first.next;
    second=second.next;
}
if(first==null)
return head.next;

second.next=second.next.next;

return head;

    }
}
