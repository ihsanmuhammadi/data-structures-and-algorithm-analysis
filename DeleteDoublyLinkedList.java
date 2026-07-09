// Java Program to delete a node from the 
// beginning of Doubly Linked List

class Node {
    int data;
    Node next;
    Node prev;

    Node(int x) {
        data = x;
        next = null;
        prev = null;
    }
}

class DeleteDoublyLinkedList {

    // Function to delete the first node (head) of the
    // list and return the second node as the new head
    static Node delHead(Node head) {
      
        // If empty, return null
        if (head == null) {
            return null;
        }

        // Store in temp for deletion later
        Node temp = head;

        // Move head to the next node
        head = head.next;

        // Set prev of the new head
        if (head != null) {
            head.prev = null;
        }

        // Return new head
        return head;
    }

    // Function to delete a node after a given node in
    // doubly linked list
    static Node deleteAfter(Node head, int key) {
        Node curr = head;

        // Iterate over Linked List to find the key
        while (curr != null) {
            if (curr.data == key)
                break;
            curr = curr.next;
        }

        // If curr is null or curr.next is null, there is no
        // node to delete
        if (curr == null || curr.next == null)
            return head;

        // Node to be deleted
        Node nodeDelete = curr.next;

        // Update the next of the current node to the next
        // of the node to be deleted
        curr.next = nodeDelete.next;

        // If the node to be deleted is not the last node,
        // update the previous pointer of the next node
        if (nodeDelete.next != null) {
            nodeDelete.next.prev = curr;
        }

        return head;
    }

    // Function to delete a node before a given node in a
    // doubly linked list
    static Node deleteBefore(Node head, int key) {
        Node curr = head;

        // Find the node with the given key
        while (curr != null) {
            if (curr.data == key)
                break;
            curr = curr.next;
        }

        // If curr is null or curr.prev is null, there is no
        // node to delete
        if (curr == null || curr.prev == null)
            return head;

        // Node to be deleted
        Node nodeToDelete = curr.prev;

        // Update the prev of the current node to the prev
        // of the node to be deleted
        curr.prev = nodeToDelete.prev;

        // If nodeToDelete's prev is not null, update its
        // next pointer to the current node
        if (nodeToDelete.prev != null) {
            nodeToDelete.prev.next = curr;
        }
        else {
          
            // If nodeToDelete is the head node
            head = curr;
        }

        return head;
    }

    // Function to delete a node at a 
    // specific position in the doubly linked list
    static Node delPos(Node head, int pos) {

        // If the list is empty
        if (head == null) {
            return head;
        }

        Node curr = head;

        // Traverse to the node at the given position
        for (int i = 1; curr != null && i < pos; ++i) {
            curr = curr.next;
        }

        // If the position is out of range
        if (curr == null) {
            return head;
        }

        // Update the previous node's next pointer
        if (curr.prev != null) {
            curr.prev.next = curr.next;
        }

        // Update the next node's prev pointer
        if (curr.next != null) {
            curr.next.prev = curr.prev;
        }

        // If the node to be deleted is the head node
        if (head == curr) {
            head = curr.next;
        }

        // Return the updated head
        return head;
    }

    // Function to delete the last node 
  	// of the doubly linked list
    static Node delLast(Node head) {
      
        if (head == null) {
            return null;
        }
        if (head.next == null) {
            return null;
        }

        // Traverse to the last node
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }

        // Update the previous node's next pointer
        if (curr.prev != null) {
            curr.prev.next = null;
        }

        // Return the updated head
        return head;
    }

    static void printList(Node head) {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data);
            if (curr.next != null) {
                System.out.print(" <-> ");
            }
            curr = curr.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Create a hardcoded doubly linked list:
        Node head = new Node(1);
        Node current = head;
        for (int i = 2; i <= 7; i++) {
            current.next = new Node(i);
            current.next.prev = current;
            current = current.next;
        }

        System.out.print("Initial list: ");
        printList(head);

        System.out.print("Delete at the beginning: ");
        head = delHead(head);
        printList(head);

        System.out.print("Deletion after a given node (node = 2): ");
        head = deleteAfter(head, 2);
        printList(head);

        System.out.print("Deletion before a given node (node = 7): ");
        head = deleteBefore(head, 7);
        printList(head);

        System.out.print("Deletion at specific position (2): ");
        head = delPos(head, 2);
        printList(head);

        System.out.print("Deletion at the end of the list: ");
        head = delLast(head);
        printList(head);
    }
}