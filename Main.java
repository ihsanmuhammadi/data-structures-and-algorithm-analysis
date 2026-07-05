class Node {
    int data;
    Node next;
    
    // Konstruktor untuk membuat node baru
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyLinkedList {
    Node head;
    // Menyisipkan elemen di awal linked list
    public void insertAtHead(int data) {
        Node newNode = new Node(data); // Membuat node baru
        newNode.next = head; // Node baru menunjuk ke node pertama
        head = newNode; // Mengubah head menjadi node baru
    }

    public void insertAtTail(int data) {
        Node newNode = new Node(data);
        
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) { 
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // Menyisipkan elemen pada posisi tertentu (dimulai dari 1)
    public void insertAtPosition(int data, int position) {
        Node newNode = new Node(data);

        // Jika posisi 1, sama seperti insert di head
        if (position == 1) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node current = head;
        int count = 1;

        // Mencari node sebelum posisi yang diinginkan
        while (current != null && count < position - 1) {
            current = current.next;
            count++;
        }

        // Jika posisi tidak valid
        if (current == null) {
            System.out.println("Posisi tidak valid!");
            return;
        }

        // Menyisipkan node baru
        newNode.next = current.next;
        current.next = newNode;
    }

    // Menghapus node pertama
    public void removeFirst() {
        if (head == null) {
            System.out.println("Linked List kosong!");
            return;
        }

        head = head.next;
    }

    // Menghapus node pada posisi tertentu (dimulai dari 1)
    public void removeAtPosition(int position) {
        if (head == null) {
            System.out.println("Linked List kosong!");
            return;
        }

        // Jika ingin menghapus node pertama
        if (position == 1) {
            head = head.next;
            return;
        }

        Node current = head;

        // Mencari node sebelum posisi yang akan dihapus
        for (int i = 1; current != null && i < position - 1; i++) {
            current = current.next;
        }

        // Posisi tidak valid
        if (current == null || current.next == null) {
            System.out.println("Posisi tidak valid!");
            return;
        }

        // Menghapus node
        current.next = current.next.next;
    }

    // Menghapus node terakhir
    public void removeLast() {
        if (head == null) {
            System.out.println("Linked List kosong!");
            return;
        }

        // Jika hanya ada satu node
        if (head.next == null) {
            head = null;
            return;
        }

        Node current = head;

        while (current.next.next != null) {
            current = current.next;
        }

        current.next = null;
    }

    // Menampilkan isi linked list
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtHead(10);
        list.insertAtHead(20);
        list.insertAtHead(30);
        System.out.print("Setelah Insert pada Head: ");
        list.display();

        list.insertAtTail(50);
        list.insertAtTail(60);
        System.out.print("Setelah Insert pada Tail: ");
        list.display();

        list.insertAtPosition(40, 3);
        System.out.print("Setelah Insert pada Posisi ke-3: ");
        list.display();

        System.out.println();
        System.out.println("\n=== Operasi Menghapus Node ===");

        // 1. Hapus node pertama
        list.removeFirst();
        System.out.print("Setelah Remove First      : ");
        list.display();

        // 2. Hapus node di tengah (posisi ke-2)
        list.removeAtPosition(2);
        System.out.print("Setelah Remove Position 2 : ");
        list.display();

        // 3. Hapus node terakhir
        list.removeLast();
        System.out.print("Setelah Remove Last       : ");
        list.display();
    }
}