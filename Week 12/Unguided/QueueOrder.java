package Tugas;

public class QueueOrder {
	Order [] orders;
	int front;
	int rear;
	int maxSize;
	
	public QueueOrder(int maxSize) {
		this.front = 0;
		this.rear = -1;
		this.maxSize = maxSize;
		this.orders = new Order[maxSize];
	}
	
	public void enqueue (Order order) {
		if (rear == maxSize - 1) {
			System.out.println("Antrian Penuh!");
			return;
		}
		rear++;
		orders[rear] = order;
		System.out.println("Pesanan telah ditambahkan ke antrian");
	}
	
	public Order dequeue() {
		if (front > rear) {
			System.out.println("Antrian Kosong!");
			return null;
		}
		
		Order temp = orders[front];
		front++;
		return temp;
	}
	
	public void display() {
		if (front > rear) {
			System.out.println("Antrian Kosong!");
			return;
		}
		
		System.out.println("Antrian pesanan: ");
		for(int i = front; i <= rear; i++) {
			orders[i].printOrder();
		}
	}
}
