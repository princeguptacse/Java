public class LinkedListDemo {
    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    static Node append(Node head, int val) {
        Node node = new Node(val);
        if (head == null) return node;
        Node cur = head;
        while (cur.next != null) cur = cur.next;
        cur.next = node;
        return head;
    }

    static Node reverse(Node head) {
        Node prev = null;
        Node cur = head;
        while (cur != null) {
            Node next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }

    static void printList(Node head) {
        StringBuilder sb = new StringBuilder();
        Node cur = head;
        while (cur != null) {
            sb.append(cur.val);
            if (cur.next != null) sb.append(" -> ");
            cur = cur.next;
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        Node head = null;
        for (int v : new int[]{10, 20, 30, 40}) {
            head = append(head, v);
        }
        System.out.print("Original: ");
        printList(head);
        head = reverse(head);
        System.out.print("Reversed: ");
        printList(head);
    }
}
