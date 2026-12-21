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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        
        ListNode news = new ListNode(Integer.MIN_VALUE); // minus infinity 
        ListNode newz = news;
        while(list1!=null && list2!=null){
            if(list1.val<=list2.val){
                news.next = list1;
                list1=list1.next;
            }
            else{
                news.next = list2;
                list2=list2.next;
            }
            news = news.next;
        }

        if(list1==null){
            news.next = list2;
        }
        else if(list2==null){
            news.next = list1;
        }

        return newz.next;
    }
}