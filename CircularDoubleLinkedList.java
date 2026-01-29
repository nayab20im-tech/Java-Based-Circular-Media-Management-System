public class CircularDoubleLinkedList {
    private Node head;
    private int noOfEnteries;

    private static class Node {
        private String mediaItem;
        private Node next;
        private Node previous;

        private Node(String mediaItem) {
            this.mediaItem = mediaItem;
            this.next = null;
            this.previous = null;
        }
    }

    public void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;
        do {
            System.out.println(temp.mediaItem);
            temp = temp.next;
        } while (temp != head);
    }

    public void addMedia(String media) {
        Node newNode = new Node(media);
        if (head == null) {
            head = newNode;
            head.next = head;
            head.previous = head;
        } else {
            Node tail = head.previous;
            newNode.next = head;
            newNode.previous = tail;
            tail.next = newNode;
            head.previous = newNode;
        }
        noOfEnteries++;
    }

    public String removeMedia(String media) {
        if (head == null) {
            return null;
        }

        Node temp = head;
        do {
            if (temp.mediaItem.equals(media)) {
                String data = temp.mediaItem;

                if (temp == head && temp.next == head) { 
                    head = null;
                } else {
                    temp.previous.next = temp.next;
                    temp.next.previous = temp.previous;

                    if (temp == head) {
                        head = temp.next;
                    }
                }
                noOfEnteries--;
                return data;
            }
            temp = temp.next;
        } while (temp != head);

        return null;
    }

    public static void main(String[] args) {
        CircularDoubleLinkedList m = new CircularDoubleLinkedList();
        System.out.println("Media List:");
        m.addMedia("Song1");
        m.addMedia("Song2");
        m.addMedia("Song3");
        m.addMedia("Song4");
        m.addMedia("Song5");
        m.addMedia("Song6");
        m.display();

        System.out.println("\nMedia List After Removing Song3:");
        m.removeMedia("Song3");
        m.display();

        System.out.println("\nMedia List After Adding Song7:");
        m.addMedia("Song7");
        m.display();
    }
}
