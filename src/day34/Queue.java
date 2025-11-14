package day34;

public class Queue {
	int size=5;
	int data[]=new int[size];
	int rear=-1,front=0;
	boolean add(int v) {
		if(rear==size-1) {
			System.out.println(" Q is Full");
			return false;
		}
		else
		{
			rear++;
			data[rear]=v;
		}
		return true;
	}
	boolean remove() {
		if(rear<front) {
			System.out.println("underflow");
			return false;
		}
		else
		{
			int v=data[front];
			front++;
			
		}
		return true;
			
		
		
	}
	void printQueue()
	{
		for(int n=front;n<=rear;n++)
		{
			System.out.println(data[n]);
		}
	}
	public static void main(String[] args) {
		System.out.println("Size=5");
		Queue q=new Queue();
		q.add(10);
		q.add(20);
		q.add(30);
		q.add(40);
		q.add(50);
	
		q.remove();
		System.out.println("dequeue");
		q.printQueue();
	}
	

}
