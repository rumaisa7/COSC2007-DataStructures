
public class strring_test {
    public static void main(String[] args) {
        StringBuffer stringBuffer = new StringBuffer("Hello");

        stringBuffer.append(" World");
        System.out.println("After append: " + stringBuffer);

        stringBuffer.insert(5, " Java");
        System.out.println("After insert: " + stringBuffer);

        stringBuffer.delete(5, 9);
        System.out.println("After delete: " + stringBuffer);

        stringBuffer.setCharAt(0, 'h');
        System.out.println("After setCharAt: " + stringBuffer);

        stringBuffer.replace(0, 5, "Hi");
        System.out.println("After replace: " + stringBuffer);
    }
} 


// define class 
// main method 
// Creating a StringBuffer Object * intialized with "Hello" 
// appending text (append) method
// Adds World to the end of the existing string 
// insert Java at index 5 **after Hello** 
// Removes characters from index 5 to 8 (" Java" is removed)
// Changes the first character ('H') to lowercase ('h').
