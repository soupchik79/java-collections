import java.util.Arrays;
public class MyArrayList<E> {
    private int size = 0;    //размер массива
    private int capacity = 10; //емкость массива
    private Object[] array = new Object[capacity];
    public void add(E data){
        if(size == capacity)
            grow();
        array[size++] = data;
    }
    public void add(E data, int index){
        if (index < size)
            grow();
        array[index] = data;
    }
    public void remove(int index) {
        for (int i = index; i < size; i++) {
            array[i] = array[i + 1];
        }
        size--;
    }
    public E get(int index){
        return (E) array[index];
    }
    public int indexOf(E data) {
        for (int i = 0; i < size; i++) {
            if (array[i] == data) {
                return i;
            }
        }
        return -1;
    }
    public boolean contains(E data) {
        for (int i = 0; i < size; i++) {
            if (array[i] == data)
                return true;
        }
        return false;
    }
    private void grow() { //прирост массива
        capacity *= 2;
        array = Arrays.copyOf(array, capacity);
    }
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("[");
        for(int i = 0; i < size; i++)
            s.append(array[i]).append(", ");
        return s.toString().substring(0, s.length()-2) + "]";
    }
    public static void main(String[] args){ //TestMain
        MyArrayList<Integer> myarr = new MyArrayList<>();
        for(int i = 1; i < 16; i++)
            myarr.add(i);
        System.out.println(myarr);
        myarr.add(0,2);
        System.out.println(myarr);
        System.out.println("Does array contains 1? "+myarr.contains(1));
        myarr.remove(0);
        System.out.println(myarr);
        myarr.remove(15);
        System.out.println(myarr);
        System.out.println("Can we get element with index of 2? Of course, we can. This element is "+myarr.get(2));
        System.out.println("Can we get index of element 15? It is "+myarr.indexOf(15));
    }
}