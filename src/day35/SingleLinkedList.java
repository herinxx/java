package day35;

class Node{
    int data;
    Node next;
    public Node(int n){
        this.data=n;
    }
    public Node(int n,Node next){
        this.data=n;
        this.next=next;
    }
public class SingleLinkedList {
	
	    private Node head;
	    private Node tail;
	    private int size;
	    public void insertfirst(int val){
	        Node node = new Node(val);
	        node.next=head;
	        head=node;
	        if(tail==null)
	        {
	            tail=head;
	        }
	        size++;
	    }
	    public void insertlast(int val){
	        if(tail==null){
	            insertfirst(val);
	            return;
	        }
	        Node node = new Node(val);
	        tail.next=node;
	        tail=node;
	        size++;
	    }
	    public  void insert(int val,int index){
	        if(head==null)
	        {
	            insertfirst(val);
	            return;
	        }
	        if(index>=size)
	        {
	            insertlast(val);
	            return;
	        }
	        Node temp = head;
	        for(int i=0;i<index-1;i++)
	        {
	            temp=temp.next;
	        }
	        Node node = new Node(val,temp.next);
	        temp.next=node;
	        size++;
	    }
	    public int deletefirst()
	    {
	        int n=head.data;
	        head=head.next;
	        size--;
	        if(head==null)
	        {
	            tail=null;
	        }
	        return n;
	    }
	    public int deletelast()
	    {
	        Node temp= head;
	        for(int i=0;i<size-2;i++)
	        {
	            temp=temp.next;
	        }
	        int n = temp.next.data;
	        temp.next=null;
	        size--;
	        return n;
	    }
	    public int delete(int index){
	        Node temp=head;
	        for(int i=0;i<index-1;i++)
	        {
	            temp=temp.next;
	        }
	        int n = temp.next.data;
	        temp.next=temp.next.next;
	        size--;
	        return n;
	    }
	    public void display(){
	        Node temp = head;
	        while(temp!=null){
	            System.out.print(temp.data+"-->");
	            temp=temp.next;
	        }
	        System.out.println("END");
	    }
	   

	    }
	    public static void main(String[] args) {
	        Scanner in = new Scanner(System.in);
	        int[] arr = new int[10];
	        int n=in.nextInt();
	        for(int j=0;j<n;j++)
	        {
	            arr[j]=in.nextInt();
	        }
	        SingleLinkedList newnode = new SingleLinkedList();
	        for(int h=0;h<n;h++)
	        {
	            newnode.insertfirst(arr[h]);
	        }
	        newnode.display();
	        newnode.insertlast(4);
	        newnode.display();
	        newnode.insert(12,3);
	        newnode.display();
	        System.out.println(newnode.deletefirst());
	        newnode.display();
	        System.out.println(newnode.deletelast());
	        newnode.display();
	        System.out.println(newnode.delete(2));
	        newnode.display();
	    }
	}

}
