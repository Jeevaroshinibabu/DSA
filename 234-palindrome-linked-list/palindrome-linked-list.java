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
    public boolean isPalindrome(ListNode head) {
        List<Integer> l=new ArrayList<>();
        ListNode curr=head;
         while(curr!=null){
            l.add(curr.val);
            curr=curr.next;
         }

         List<Integer> r= new ArrayList<>();
         for(int i=l.size()-1;i>=0;i--){
            r.add(l.get(i));
         }
         int t=0;
        for(int i=0;i<l.size()-1;i++){
            if(l.get(i)!=r.get(i)){
                t=-1;
                break;
            }
        }
        if(t==-1) return false;
        return true;
        
    }
}