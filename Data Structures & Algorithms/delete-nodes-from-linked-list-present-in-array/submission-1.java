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
    public ListNode modifiedList(int[] nums, ListNode head) {
        //use a hashset to o(1) check nums, just loop through your linked list
        //till we removed all things which match with our set then return the 
        //head. 
        HashSet<Integer> check = new HashSet<>(); 
        for(int i : nums){
            check.add(i); 
        }
        ListNode newHead = head; 
        while(check.contains(newHead.val)){
            newHead = newHead.next; 
        }
        ListNode tmp = newHead; 
        while(tmp != null) {
            ListNode next = tmp.next; 
            while(next != null && check.contains(next.val)){
                next = next.next; 
            }
            tmp.next = next; 
            tmp = next; 
        }
        return newHead; 
    }
}
