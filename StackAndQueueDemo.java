import java.util.ArrayDeque;
import java.util.Deque;

public class StackAndQueueDemo {
    public static boolean isBalanced(String expr) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : expr.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((ch == ')' && top != '(')
                        || (ch == ']' && top != '[')
                        || (ch == '}' && top != '{')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String[] tests = {"{[()]}", "(a + [b * c])", "([)]", "((("};
        for (String t : tests) {
            System.out.printf("%-16s -> balanced=%b%n", t, isBalanced(t));
        }
    }
}
