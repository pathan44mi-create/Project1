package Java;

public class Keyword {

    class Parent {
        int x = 10;
    }

    class Child extends Parent {
        int x = 20;

        void show() {
            System.out.println("Childs X"+":"+x);        // 20 (Child’s x)
            System.out.println("Childs X"+":"+this.x);   // 20 (Child’s x)
            System.out.println("Parent's X"+":"+super.x);  // 10 (Parent’s x)
        }
    }

    public static void main(String[] args) {
        // Create an instance of Keyword first, because Child is an inner class
        Keyword kword = new Keyword();
        Child S = kword.new Child();
    	
        S.show();
    }
}