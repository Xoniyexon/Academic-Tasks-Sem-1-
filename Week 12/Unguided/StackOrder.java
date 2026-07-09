package Tugas;

public class StackOrder {
	Order[] history;
	int top;
	int maxSize;

	public StackOrder(int maxSize) {
		this.history = new Order[maxSize];
		this.top = -1;
		this.maxSize = maxSize;
	}

	public void push(Order order) {
		if (top == maxSize - 1) {
			System.out.println("History penuh!");
			return;
		}
		top++;
		history[top] = order;
		System.out.println("Pesanan " + order.namaCust + " sudah diselesaikan.");
	}
	public void display() {
	    if (top == -1) {
	        System.out.println("History kosong!");
	        return;
	    }
	    

	    System.out.println("History pesanan selesai: ");
	    for (int i = top; i >= 0; i--) {
	    	history[i].printOrder();
	    }
	    
	}
}