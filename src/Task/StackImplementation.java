package Task;
public class StackImplementation {
    public static void main(String[] args) {
        StackOperations stack = new StackOperations(3);

        stack.push(5);
        stack.push(10);
        stack.push(15);

        System.out.println(stack.pop());
        System.out.println(stack.peak());
        System.out.println(stack.isEmpty());
    }
}