package Java;

public class StringExample {
	public static void main(String[] args) {

        // Creating Strings
        String name = "Selenium";
        String S = " WebDriver";

        // Concatenation
        String fullName = name + S;

        System.out.println("Concatenated String: " + fullName);

        // Length
        System.out.println("Length: " + fullName.length());

        // Convert to Uppercase
        System.out.println("Uppercase: " + fullName.toUpperCase());

        // Check if contains word
        System.out.println("Contains 'Web'? " + fullName.contains("Web"));

        // Compare Strings
        String another = "Selenium WebDriver";
        System.out.println("Equals Comparison: " + fullName.equals(another));
    }

}
