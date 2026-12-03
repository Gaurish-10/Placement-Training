import java.util.Scanner;

public class CLL {
    private Node tail;

    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public void insert(int data) {
        Node newNode = new Node(data);

        if (tail == null) {
            tail = newNode;
            tail.next = tail;
            return;
        }

        newNode.next = tail.next;
        tail.next = newNode;
        tail = newNode;
    }

    public boolean delete(int data) {
        if (tail == null) {
            return false;
        }

        Node head = tail.next;

        if (head == tail && head.data == data) {
            tail = null;
            return true;
        }

        if (head.data == data) {
            tail.next = head.next;
            return true;
        }

        Node current = head;
        while (current.next != head && current.next.data != data) {
            current = current.next;
        }

        if (current.next == head) {
            return false;
        }

        if (current.next == tail) {
            tail = current;
        }
        current.next = current.next.next;
        return true;
    }

    public void display() {
        if (tail == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = tail.next;
        do {
            System.out.print(current.data);
            if (current.next != tail.next) {
                System.out.print(" -> ");
            }
            current = current.next;
        } while (current != tail.next);
        System.out.println(" -> " + tail.next.data);
    }

    public void circularlinkedlist() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nCircular Linked List Menu");
            System.out.println("1. Add element");
            System.out.println("2. Delete node");
            System.out.println("3. Print list");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid option.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter the element to add: ");
                    if (scanner.hasNextInt()) {
                        insert(scanner.nextInt());
                        System.out.println("Element added.");
                    } else {
                        System.out.println("Please enter a valid integer.");
                        scanner.next();
                    }
                    break;
                case 2:
                    System.out.print("Enter the value to delete: ");
                    if (scanner.hasNextInt()) {
                        int data = scanner.nextInt();
                        if (delete(data)) {
                            System.out.println("Node deleted.");
                        } else {
                            System.out.println("Node not found.");
                        }
                    } else {
                        System.out.println("Please enter a valid integer.");
                        scanner.next();
                    }
                    break;
                case 3:
                    display();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Select 1 to 4.");
            }
        }
    }

    public static void main(String[] args) {
        CLL list = new CLL();
        list.circularlinkedlist();
    }
}
