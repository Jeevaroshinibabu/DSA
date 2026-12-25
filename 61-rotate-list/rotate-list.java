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
    public ListNode rotateRight(ListNode head, int l) {
        if (head == null || head.next == null || l == 0) {
            return head;
        }

        List<Integer> k = new ArrayList<>();
        ListNode curr = head;
        while (curr != null) {
            k.add(curr.val);
            curr = curr.next;
        }

        l = l % k.size();
        while (l > 0) {
            int lastElement = k.remove(k.size() - 1);
            k.add(0, lastElement);
            l--;
        }

        curr = head;
        for (int val : k) {
            curr.val = val;
            curr = curr.next;
        }
        return head;
    }
}
