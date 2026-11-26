import java.util.*;
public class MySingleLinkedList<E> {
    private class Node {
        E data ; //элемент
        Node next; //ссылка на следующий элемент
        public Node(E data, Node next){ //конструктор
            this.data = data;
            this.next = next;
        }
    }
    private int size = 0;
    private Node head = null; //"голова"
    public void add(E data) {
        if(head == null) {
            head = new Node(data, null);
            return;
        }
        Node current = head; //текущий элемент
        while(current.next != null) {
            current = current.next;
        }
        current.next = new Node(data, null);
        size++;
    }
    public void addFirst(E data) {
        if(head == null) {
            head = new Node(data, null);
            size++;
        }
        head = new Node(data, head);
        size++;
    }
    public E get(int index) {
        Node cur = head;
        while(index-->0){
            cur = cur.next;
            }
        return cur.data;

    }
    public void add(E data, int index) {
        Node newNode = new Node(null, null);
        if (head == null) {
            addFirst(data);
            return;
        }
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");}
        Node cur = head;
        for(int i = 0; i < index-1; i++) {
            cur = cur.next;
        }
        newNode.next = cur.next;
        cur.next = newNode;
        size++;
    }
    public void remove(int index) {
        if (index<0 || index>=size)
            throw new IndexOutOfBoundsException();
        if(index == 0){
            head = head.next;
            size--;
        }
        Node cur = head;
        for(int i = 0; i < index-1; i++) {
            cur = cur.next;
        }
        Node del = new Node(null, null);
        cur.next = del.next;
        del.next = cur.next;
        del.next = null;
        size--;

    }
    public int indexOf(E data){
        Node cur = head;
        for(int i = 0; i < size; i++) {
            if(data == cur.data) {
                return i;
            }
            cur = cur.next;
        }
        return -1;
    }
    public boolean contains(E data){
        return indexOf(data) != -1;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node cur = head;
        while(cur != null) {
            sb.append(cur.data).append(", ");
            cur = cur.next;
        }
        return sb.toString().substring(0, sb.length()-2) + "]";
    }
    public static void main(String[] args) {
        MySingleLinkedList<Integer> arr = new MySingleLinkedList<>();
        for(int j = 1;j<21;j++) {
            arr.add(j);}
        System.out.println(arr);
        System.out.println(arr.indexOf(4));
        };
        }
