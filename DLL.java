import java.util.Scanner;

public class DLL {
    private Node head;
    private Node tail;

    private static class Node {
        int data;
        Node previous;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
            return;
        }

        tail.next = newNode;
        newNode.previous = tail;
        tail = newNode;
    }

    public boolean delete(int data) {
        if (head == null) {
            return false;
        }

        Node current = head;
        while (current != null && current.data != data) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        if (current.previous != null) {
            current.previous.next = current.next;
        } else {
            head = current.next;
        }

        if (current.next != null) {
            current.next.previous = current.previous;
        } else {
            tail = current.previous;
        }

        return true;
    }

    public void display() {
        if (head == null) {
            System.out.println("null");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" <-> ");
            }
            current = current.next;
        }
        System.out.println(" <-> null");
    }

    public static void doublylinkedlist() {
        DLL list = new DLL();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nDoubly Linked List Menu");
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
                        list.insert(scanner.nextInt());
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
                        if (list.delete(data)) {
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
                    list.display();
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
        doublylinkedlist();
    }
}
