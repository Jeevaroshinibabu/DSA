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
    public void reorderList(ListNode head) {
        List<Integer> h=new ArrayList<>();
        ListNode curr=head;
        while(curr!=null){
            h.add(curr.val);
            curr=curr.next;
        }
        int l=0;
        int r=h.size()-1;
        int m=l+(r-l)/2;

        List<Integer> p=new ArrayList<>();

        while(l<=r){
            if(l!=r){
            p.add(h.get(l));
            p.add(h.get(r));}else{
                p.add(h.get(l));
            }
            l++;
            r--;

        }
        curr=head;
        for (int val : p) {
            curr.val = val;
            curr = curr.next;
        }
        
    }
}