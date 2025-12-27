public class Queue {
    static int[] arr;
    static int size;
    static int rear = -1;

    // Constructor to initialize the queue with a given size
    public Queue(int n) {
        arr = new int[n];
        size = n;
    }

    // Check if the queue is empty
    public boolean isEmpty() {
        return rear == -1;
    }

    // Add an element to the queue (enqueue)
    public void add(int data) {
        if (rear == size - 1) {
            System.out.println("Full queue");
            return;
        }
        rear++;
        arr[rear] = data;
    }

    // Remove an element from the queue (dequeue)
    public int remove() {
        if (isEmpty()) {
            System.out.println("Empty queue");
            return -1;  // Indicating queue is empty
        }
        int front = arr[0];
        // Shift all elements to the left
        for (int i = 0; i < rear; i++) {
            arr[i] = arr[i + 1];
        }
        rear--;
        return front;
    }

    // Peek at the front element of the queue without removing it
    public int peek() {
        if (isEmpty()) {
            System.out.println("Empty queue");
            return -1;  // Indicating queue is empty
        }
        return arr[0];
    }

    public static void main(String[] args) {
        Queue q = new Queue(5); // Queue of size 5
        q.add(1);
        q.add(2);
        q.add(3);
        
        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
