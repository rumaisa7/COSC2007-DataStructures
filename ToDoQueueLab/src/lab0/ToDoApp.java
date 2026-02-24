package lab0;

import java.util.Scanner;

// import scanner so that we can read user input from (system.in)
public class ToDoApp { // declare a public class 

    static class Node { // define a nested static class node
        String data;  	// contains one element in the linked list (queue node)
        Node next; // link to the next node
        Node(String d) { data = d; }
    }
    
    // defines a simpleQueue class
    // front points to the oldest item where we delete
    // rear point to the newest items where we dd
    // size keeps track of how many items are in the queue

    static class SimpleQueue {
        private Node front; 
        private Node rear; 
        private int size;
        
     // adds a task at the rear of the queue
     // if queue is empty front and rear both point to the new node
     // time complexity o(1)
        
        void enqueue(String item) {
            Node n = new Node(item);
            if (rear == null) {        
                front = rear = n;
            } else {
                rear.next = n;
                rear = n;
            }
            size++;
        }

     // removes and returns the oldest task 
     // if queue is empty, return null 
        String dequeue() {
            if (front == null) {
				return null;
			} 
            String val = front.data;
            front = front.next;
            if (front == null) {
				rear = null;
			} 
            size--;
            return val;
        }
        
       // isEmpty checks if queue has no tasks

        boolean isEmpty() { return size == 0; }
        int size() { return size; }
        
      // prints all tasks in the queue in order 

        void printAll() {
            if (isEmpty()) {
                System.out.println("[Queue is empty]");
                return;
            }
            System.out.println("\n--- TO-DO items (oldest → newest) ---");
            Node cur = front;
            int i = 1;
            while (cur != null) {
                System.out.println(i + ") " + cur.data);
                cur = cur.next;
                i++;
            }
            System.out.println("-------------------------------------\n");
        }
    }
    
  // We create a Scanner to read user input and a new SimpleQueue to store tasks
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SimpleQueue q = new SimpleQueue();
        
  // Display welcome message
  // use running = true to keep the menu loop running untill user exits

        System.out.println("Welcome to TO-DO Queue (COSC2007)");
        boolean running = true;
        
// menu loop 
        
        while (running) {
            printMenu();
            int choice = readInt(sc, "Choose 1=Add, 2=Delete, 3=Print, 0=Exit: ");

   // If user chooses 1: ask for task, check it’s not empty, add to queue.
           
            switch (choice) {
                case 1: // Add
                    System.out.print("Enter deliverable/task: ");
                    String task = sc.nextLine().trim();
                    if (task.isEmpty()) {
                        System.out.println("Task cannot be empty.");
                    } else {
                        q.enqueue(task);
                        System.out.println("Added: " + task);
                    }
                    break;
                    
   // If user chooses 2: remove oldest item.

                case 2: 
                    String removed = q.dequeue();
                    if (removed == null) {
                        System.out.println("Nothing to delete (queue is empty).");
                    } else {
                        System.out.println("Deleted (oldest): " + removed);
                    }
                    break;
                    
  // If user chooses 3: print all tasks.

                case 3: 
                    q.printAll();
                    break;
                    
  // if user chooses 0: stop loop and exit

                case 0: 
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1) Add (enqueue)");
        System.out.println("2) Delete (dequeue)");
        System.out.println("3) Print");
        System.out.println("0) Exit");
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine();
            try { return Integer.parseInt(line.trim()); }
            catch (NumberFormatException e) { System.out.println("Please enter a number."); }
        }
    }
}
