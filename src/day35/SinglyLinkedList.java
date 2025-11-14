package day35;


//
class Node{
	 int data;
	 Node next;
public Node(int data)
{
	this.data=data;  // Constructor to create a new node
	this.next=null;// Initially, the next pointer is null
}


public class SinglyLinkedList {
	Node head;
	public SinglyLinkedList(int data)
	{
		this.head=null;//head node
	}
	//method (function) insert another new node
public void append(int data)
{
	Node newNode=new Node(data);
	if(head==null)
	{
		head=newNode;
		return;
	}
	 Node current = head;
     while (current.next != null) {
         current = current.next;
     }

     current.next = newNode;
 }

	
	
}
	
	
	 
	 }

}
