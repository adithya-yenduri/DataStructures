package Task;
public class ArrayListImplementation {
    
    public static void main(String[] args) {
        ArrayListClass al = new ArrayListClass();
        al.add(20);
        al.add(34);
        System.out.println(al.size());
        System.out.println(al.get(0));
        al.remove(0);
        System.out.println(al.size());
        al.add(42);
        al.add(32);
        System.out.println(al.size());
        al.set(0,37);
        for (int i =0;i<al.size();i++){
            System.out.println(al.get(i));
        }
    }
    }

