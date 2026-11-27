public class linked_list {

    class Node{
      String data;
      Node next;

      Node(String data){
        this.data=data;
        this.next=null;

      }
    }

    Node head;

    public void addFirst(String data){
      Node newNode = new Node(data);

      if(head==null){
        head=newNode;
        return;


      }
      newNode.next=head;
      head=newNode;

    }
    public void show(){
      Node temp=head;
      while (temp!=null) {
        System.out.print(temp.data+ "->");
        temp=temp.next;
        
      }
    }

    public static void main(String[] args) {
      linked_list list = new linked_list();
      list.addFirst("2");
      list.addFirst("1");
      list.show();
    }
  
}


