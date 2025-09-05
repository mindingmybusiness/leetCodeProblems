package lists;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

class ListNode {
	int val;
	ListNode next;

	ListNode() {
	}

	ListNode(int val) {
		this.val = val;
	}

	ListNode(int val, ListNode next) {
		this.val = val;
		this.next = next;
	}
}

public class MergeLists {
	public static void main(String[] args) {
		List list1 = new LinkedList<Integer>(List.of(1,4,5));
		List list2 = new LinkedList<Integer>(List.of(1,3,4));
		List list3 = new LinkedList<Integer>(List.of(2,6));
		
		
		
	}

	public static ListNode mergeKLists(ListNode[] lists) {
		LinkedList<Integer> mergedList = new LinkedList<Integer>();
		for(ListNode list: lists) {
			while(list != null) {
				mergedList.add(list.val);
				list = list.next;
			}
		}
		Collections.sort(mergedList);
		
		ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for (int val : mergedList) {
            current.next = new ListNode(val);
            current = current.next;
        }

        return dummy.next;
		
		
	}
}
