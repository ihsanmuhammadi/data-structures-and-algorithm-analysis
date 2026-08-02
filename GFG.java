import java.util.LinkedList;
import java.util.Queue;
import java.util.ArrayList;

// Structure for a Binary Search Tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int x) {
        data = x;
        left = null;
        right = null;
    }
}

public class GFG {

    // Insert a node into the BST
    static Node insert(Node root, int key) {

        // If tree is empty, create a new node
        if (root == null) {
            return new Node(key);
        }

        // Insert into the left subtree
        if (key < root.data) {
            root.left = insert(root.left, key);
        }

        // Insert into the right subtree
        else {
            root.right = insert(root.right, key);
        }

        return root;
    }

    // Print the tree in level order
    static void printTree(Node root) {
        if (root == null) {
            System.out.print("[]");
            return;
        }

        ArrayList<String> ans = new ArrayList<>();
        Queue<Node> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            Node curr = q.poll();

            if (curr == null) {
                ans.add("N");
            } else {
                ans.add(String.valueOf(curr.data));
                q.offer(curr.left);
                q.offer(curr.right);
            }
        }

        // Remove trailing N's
        while (!ans.isEmpty() && ans.get(ans.size() - 1).equals("N")) {
            ans.remove(ans.size() - 1);
        }

        System.out.print("[");
        for (int i = 0; i < ans.size(); i++) {
            System.out.print(ans.get(i));
            if (i + 1 < ans.size()) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }

    public static void main(String[] args) {

        // Create the BST
        //        22
        //       /  \
        //     12    30
        //    /  \
        //   8    20
        //          \
        //           21

        Node root = new Node(22);
        root.left = new Node(12);
        root.right = new Node(30);
        root.left.left = new Node(8);
        root.left.right = new Node(20);
        root.left.right.right = new Node(21);

        int key = 15;

        root = insert(root, key);

        printTree(root);
    }
}