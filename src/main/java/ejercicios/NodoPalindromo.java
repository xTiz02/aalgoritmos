package ejercicios;


import ejercicios.util.ListNode;

public class NodoPalindromo {
    public static void main(String[] args) {
        ListNode head = new ListNode(16, new ListNode(26, new ListNode(26,new ListNode(16))));

        System.out.println("size: " + size(head));
        //print(head);
        //print(reverse(head));
        //System.out.println("\n");
        System.out.println("Es palíndromo: "+isPalindrome(head));
        int x  = 2^8;//sale 10 porque el operador ^ es un xor y 2 en binario es 10 y 8 es 1000 entonces 10 xor 1000 = 1010 = 10
        //System.out.println(x);
    }

    public static boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) { //para que el slow quede en la mitad de la lista(1,2,'2',1);(1,2,'3',2,1) el '' siempre será el slow
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode rev = null;
        if(fast!=null){
            rev = reverse(slow.next);
        }else {
            rev = reverse(slow);
        }

        while (rev!=null){
            if (rev.val!=head.val){
                return false;
            }
            head = head.next;
            rev = rev.next;
        }
        return true;
    }
    public static ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null){
            ListNode next = curr.next;//guarda el nodo del current
            curr.next = prev;//convierte el current en un nodo con val y next igual a null(prev sera la lista inversa)
            prev = curr;//luego el prev sera el current
            curr = next;//el current se convierte en el siguiente nodo
        }
        return prev;
    }
    public static int size(ListNode head){
        int size = 0;
        while (head != null){
            size++;
            head = head.next;
        }
        return size;
    }
    public static void print(ListNode head){
        while (head!=null){
            System.out.print(head.val + " ");
            head = head.next;
        }
    }



}