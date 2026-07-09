// Java Program to insert a node at the beginning of a
// doubly linked list

class Node {
    int data;
    Node next, prev;

    Node(int newData) {
        data = newData;
        next = prev = null;
    }
}

public class InsertDoublyLinkedList {

    // Function to insert a new node at the front of
    // doubly linked list
    public static Node insertAtFront(Node head, int newData) {

        // Create a new node
        Node newNode = new Node(newData);

        // Make next of new node as head
        newNode.next = head;

        // Change prev of head node to new node
        if (head != null) {
            head.prev = newNode;
        }

        // Return the new node as the head of the doubly
        // linked list
        return newNode;
    }

    public static Node insertAfter(Node head, int key, int newData) {
        Node curr = head;

        // Iterate over Linked List to find the key
        while (curr != null) {
            if (curr.data == key)
                break;
            curr = curr.next;
        }

        // If curr becomes null, the given key is not found in the linked list
        if (curr == null)
            return head;

        // Create a new node
        Node newNode = new Node(newData);

        // Set prev of new node to the given node
        newNode.prev = curr;

        // Set next of new node to the next of the given node
        newNode.next = curr.next;

        // Update next of the given node to new node
        curr.next = newNode;

        // Update the prev of new node's next with the new node
        if (newNode.next != null)
            newNode.next.prev = newNode;

        return head;
    }

    public static Node insertBefore(Node head, int key,
                                    int newData) {
        Node curr = head;

        // Iterate over Linked List to find the key
        while (curr != null) {
            if (curr.data == key) {
                break;
            }
            curr = curr.next;
        }

        // If curr becomes null, the given key is not found
        // in the linked list
        if (curr == null) {
            return head;
        }

        // Create a new node
        Node newNode = new Node(newData);

        // Set prev of new node to prev of given node
        newNode.prev = curr.prev;

        // Set next of new node to given node
        newNode.next = curr;

        // Update next of given node's prev to new node
        if (curr.prev != null) {
            curr.prev.next = newNode;
        }
        else {
            // If the current node is the head, update the
            // head
            head = newNode;
        }

        // Update prev of given node to new node
        curr.prev = newNode;

        return head;
    }

    // Function to insert a new 
    // node at a given position
    static Node insertAtPos(Node head, int pos, int new_data) {

        // Create a new node
        Node new_node = new Node(new_data);

        // Insertion at the beginning
        if (pos == 1) {
            new_node.next = head;

            // If the linked list is not empty, 
            // set the prev of head to new node
            if (head != null)
                head.prev = new_node;

            // Set the new node as the head of linked list
            head = new_node;
            return head;
        }

        Node curr = head;
        // Traverse the list to find the node before the
        // insertion point
        for (int i = 1; i < pos - 1 && curr != null; ++i) {
            curr = curr.next;
        }

        // If the position is out of bounds
        if (curr == null) {
            return head;
        }

        // Set the prev of new node to curr
        new_node.prev = curr;

        // Set the next of new node to next of curr
        new_node.next = curr.next;

        // Update the next of current node to new node
        curr.next = new_node;

        // If the new node is not the last node, 
        // update prev of next node to new node
        if (new_node.next != null)
            new_node.next.prev = new_node;

        // Return the head of the doubly linked list
        return head;
    }

    // Function to insert a new node at the end of the
    // doubly linked list
    public static Node insertEnd(Node head, int newData) {

        // Create a new node
        Node newNode = new Node(newData);

        // If the linked list is empty, set the new node as
        // the head
        if (head == null) {
            head = newNode;
        } else {
            Node curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }

            // Set the next of last node to the new node
            curr.next = newNode;

            // Set the prev of new node to the last node
            newNode.prev = curr;
        }

        return head;
    }

    // Function to print the doubly linked list
    public static void printList(Node head) {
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
        // 4 <-> 5 <-> 7
        Node head = new Node(4);
        head.next = new Node(5);
        head.next.prev = head;
        head.next.next = new Node(7);
        head.next.next.prev = head.next;

        // Insert a new node at the front of the list
        System.out.print("Inserting Node with data 1 af the front of the list :");
        head = insertAtFront(head, 1);
        printList(head);

        // Insert a new node after node with data
        System.out.print("Inserting Node with data 6 after node 5 :");
        head = insertAfter(head, 5, 6);
        printList(head);

        // Insert a new node before node with data 3
        System.out.print("Inserting Node with data 3 before node 4: ");
        head = insertBefore(head, 4, 3);
        printList(head);

        // Insert new node with data 2 at position 2
        System.out.print("Inserting Node with data 2 at position 2: ");
        head = insertAtPos(head, 2, 2);
        printList(head);

        // Insert a new node with data 8 at the end
        System.out.print("Inserting Node with data 8 at the end of the list: ");
        head = insertEnd(head, 8);
        printList(head);
    }
}