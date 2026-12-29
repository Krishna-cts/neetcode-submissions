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

ListNode result=head;
ListNode results=head;

int size=0;

while(head!=null){
    head=head.next;
    size++;
}
int remove=size+1-n;
head=result;
int i=1;
if(size==1) return null;
if(remove==1) return results.next;
while(head!=null){
    if(i==remove-1){
    head.next=head.next.next;
    break;
    }
    else head=head.next;
    i++;
}
return results;

    }
}
