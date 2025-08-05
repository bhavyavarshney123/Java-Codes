public class LLL {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
        public static void display(Node head){
            Node temp=head;
            while(temp!=null){
                System.out.println(temp.data+"");
                temp=temp.next;
            }
        }
        public static void usingRecursion(Node head){
            if(head==null){
                return;
            }
            System.out.println(head.data+"");
            usingRecursion(head.next);
        }
        public static void displayReverse(Node head){
            if(head==null){
                return;
            }
            usingRecursion(head.next);
            System.out.println(head.data+"");
        }
        public static void pcount(Node head){
            int count=0;
            Node curr=head;
            
            while(curr!=null){
                count++;
                curr=curr.next;
                
                
            }
            System.out.println(count);
        }

        
    }
    public static void main(String[] args) {
        Node a=new Node(5);
        Node b=new Node(6);
        Node c=new Node(7);
        Node d=new Node(8);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=null;
        //Node temp=a;
        // for(int i=1;i<=4;i++){
        //     System.out.print(temp.data);
        //     temp=temp.next;

              
        // }
        Node.pcount(a);

       
        
        
        
        
    }
    
}
