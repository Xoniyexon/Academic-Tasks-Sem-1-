package Quiz;

public class FeedingQueue {
	private int[] queueArray;
	private int front;
	private int rear;
	private int size;
	private int capacity;

	public FeedingQueue(int capacity) {
		this.capacity = capacity;
		this.queueArray = new int[capacity];
		this.front = 0;
		this.rear = -1;
		this.size = 0;
	}

	public boolean isEmpty() {
		return size == 0;
	}

	public boolean isFull() {
		return size == capacity;
	}

	public boolean enqueue(int id) {
		if (isFull()) {
			System.out.println("The feeding queue is full. Cannot add more chickens.");
			return false;
		}
		rear = (rear + 1) % capacity;
		queueArray[rear] = id;
		size++;
		return true;
	}

	public int dequeue() {
		if (isEmpty()) {
			System.out.println("The feeding queue is empty. No chickens to feed.");
			return -1;
		}

		int id = queueArray[front];
		front = (front + 1) % capacity;
		size--;
		return id;
	}

	public void viewQueue() {
		if (isEmpty()) {
			System.out.println("The feeding queue is empty.");
			return;
		}

		System.out.println("\n=== Current Feeding Queue ===");
		int current = front;
		for (int i = 0; i < size; i++) {
			System.out.printf("Position %d: Chicken ID %d\n", (i + 1), queueArray[current]);
			current = (current + 1) % capacity;
		}
		System.out.println("=============================");
	}
}