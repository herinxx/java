package day34;

public class StackUsingArrays {



		int size=5;
		int data[]=new int[size];
		int top=-1;
		boolean push(int add) {
			//increment top
			if(top ==size-1)
			{
				System.out.println("Stack is Full");
				return false;
			}
			else
			{
				top++;
				data[top]=add;
			}
			return true;
			}
		int pop() {
			if(top==-1)
			{
				System.out.println("Empty");
				return -111;
			}
			else
			{
				int v=data[top];
				top--;
				return v;
			}
			
		}
		void printStack() {
			for(int k:data)
			{
				System.out.println(k);
			}
		}
		boolean isEmpty() {
			if(top==-1)
			{
				return true;
			}
			else
			
				return false;
		
			
		}
		
		public static void main(String[] args)
		{
			StackUsingArrays stack=new StackUsingArrays();
			stack.push(10);
			stack.push(20);
			stack.push(30);
			int ans=stack.pop();
			
			System.out.println(ans);
			StackUsingArrays stack1=new StackUsingArrays();
			stack1.push(40);
			stack1.push(50);
			stack.pop();
			stack1.push(60);
			stack1.push(70);
			stack1.push(80);
			stack1.push(90);
			stack.printStack();
			
		}
		}
		
		
	


