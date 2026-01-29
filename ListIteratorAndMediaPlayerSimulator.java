import java.util.Scanner;
import java.util.NoSuchElementException;

public class ListIteratorAndMediaPlayerSimulator {
    private Node head;
    private int noOfEntries;

    private static class Node {
        private String mediaItem;
        private Node next;
        private Node previous;

        private Node(String mediaItem) {
            this.mediaItem = mediaItem;
        }
    }

    public class ListIterator {
        private Node current;
        private Node lastReturned;

        public ListIterator() {
            this.current = head;
            this.lastReturned = null;
        }

        public boolean hasNext() {
            return current != null;
        }

        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements in the list");
            }
            lastReturned = current;
            String data = current.mediaItem;

            // Move to next song, loop back to head if at the last song
            if (current.next == head) {
                current = head; // Wrap around to the first song
            } else {
                current = current.next;
            }
            return data;
        }

        public boolean hasPrevious() {
            return lastReturned != null;
        }

        public String previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException("No more elements in the list");
            }

            // Move to the previous song, loop back to the last song if at the first
            if (lastReturned == head) {
                lastReturned = head.previous; // Wrap around to the last song
            } else {
                lastReturned = lastReturned.previous;
            }

            current = lastReturned;
            return lastReturned.mediaItem;
        }

        public void set(String newData) {
            if (lastReturned != null) {
                lastReturned.mediaItem = newData;
            } else {
                throw new IllegalStateException("No element to update");
            }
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
            Node last = head.previous; 
            newNode.next = head;
            head.previous = newNode;
            newNode.previous = last;
            last.next = newNode;
        }
        noOfEntries++;
    }

    public String removeMedia(String media) {
        if (head == null) return null;

        Node temp = head;
        do {
            if (temp.mediaItem.equals(media)) {
                if (temp == head && temp.next == head) {
                    head = null;
                } else {
                    temp.previous.next = temp.next;
                    temp.next.previous = temp.previous;
                    if (temp == head) {
                        head = temp.next;
                    }
                }
                noOfEntries--;
                return temp.mediaItem;
            }
            temp = temp.next;
        } while (temp != head);

        return null;
    }

    public static void main(String[] args) {
        ListIteratorAndMediaPlayerSimulator m = new ListIteratorAndMediaPlayerSimulator();
        System.out.println("Media List");
        m.addMedia("Bohemian Rhapsody");
        m.addMedia("Stairway to Heaven");
        m.addMedia("Uptown Funk");
        m.addMedia("Billie Jean");
        m.addMedia("Imagine");
        m.addMedia("Rolling in the Deep");
        m.display();

        ListIteratorAndMediaPlayerSimulator.ListIterator iterator = m.new ListIterator();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\nMedia Player Menu:");
            System.out.println("1. Play next song");
            System.out.println("2. Play previous song");
            System.out.println("3. Update current song");
            System.out.println("4. Display media list");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                if (iterator.hasNext()) {
                    System.out.println("Now Playing: " + iterator.next());
                } else {
                    System.out.println("End of playlist.");
                }
            } else if (choice == 2) {
                if (iterator.hasPrevious()) {
                    System.out.println("Now Playing: " + iterator.previous());
                } else {
                    System.out.println("Start of playlist.");
                }
            } else if (choice == 3) {
                System.out.print("Enter new song title: ");
                String newTitle = scanner.nextLine();
                try {
                    iterator.set(newTitle);
                    System.out.println("Song updated successfully.");
                } catch (IllegalStateException e) {
                    System.out.println("No song selected to update.");
                }
            } else if (choice == 4) {
                m.display();
            } else if (choice == 5) {
                exit = true;
                System.out.println("Exiting Media Player.");
            } else {
                System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }
}
