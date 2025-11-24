public class MergeTwoList {
//    You are given the heads of two sorted linked lists list1 and list2.
//    Merge the two lists into one sorted list. The list should be made by splicing together the nodes of the first two lists.
//    Return the head of the merged linked list.
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
}
public static ListNode mergeTwoList(ListNode listOne, ListNode listTwo) {

        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;

        while(listOne != null && listTwo != null) {
            if (listOne.val <= listTwo.val) {
                current.next = listOne;
                listOne = listOne.next;
            } else {
                current.next = listTwo;
                listTwo = listTwo.next;
            }
            current = current.next;
        }
        current.next = (listOne != null) ? listOne : listTwo;

        return dummy.next;

}

    }



    // Singly-linked list node
//    static class ListNode {
//        int val;
//        ListNode next;
//
//        ListNode(int val) {
//            this.val = val;
//        }
//    }
//
//    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
//        ListNode dummy = new ListNode(-1);
//        ListNode current = dummy;
//
//        while (list1 != null && list2 != null) {
//            if (list1.val <= list2.val) {
//                current.next = list1;
//                list1 = list1.next;
//            } else {
//                current.next = list2;
//                list2 = list2.next;
//            }
//            current = current.next;
//        }
//
//        // Attach remaining nodes (whichever list is not empty)
//        current.next = (list1 != null) ? list1 : list2;
//
//        return dummy.next;
//    }
//
//    public static void main(String[] args) {
//
//        // Build list1: 1 -> 2 -> 4
//        ListNode list1 = new ListNode(1);
//        list1.next = new ListNode(2);
//        list1.next.next = new ListNode(4);
//
//        // Build list2: 1 -> 3 -> 4 -> 5
//        ListNode list2 = new ListNode(1);
//        list2.next = new ListNode(3);
//        list2.next.next = new ListNode(4);
//        list2.next.next.next = new ListNode(5);
//
//        // Merge
//        ListNode merged = mergeTwoLists(list1, list2);
//
//        // Print merged list
//        while (merged != null) {
//            System.out.print(merged.val);
//            if (merged.next != null) System.out.print(" -> ");
//            merged = merged.next;
//        }
//    }
//}
