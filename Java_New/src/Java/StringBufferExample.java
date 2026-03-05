package Java;

public class StringBufferExample {

    public static void main(String[] args) {

        // Creating StringBuffer object
        StringBuffer sb = new StringBuffer("Selenium");

        // Append
        sb.append(" WebDriver");
        System.out.println("After append: " + sb);

        // Insert
        sb.insert(8, " Automation");
        System.out.println("After insert: " + sb);

        // Replace
        sb.replace(8, 18, " Testing");
        System.out.println("After replace: " + sb);

        // Delete
        sb.delete(8, 16);
        System.out.println("After delete: " + sb);

        // Reverse
        sb.reverse();
        System.out.println("After reverse: " + sb);
    }
}
