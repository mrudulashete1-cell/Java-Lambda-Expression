// LambdaExpressionDemo.java

interface Greeting {
    void sayHello();
}

public class LambdaExpressionDemo {
    public static void main(String[] args) {

        // Lambda Expression Implementation
        Greeting greet = () -> System.out.println("Hello! Welcome to Java Lambda Expressions.");

        // Calling the method
        greet.sayHello();
    }
}