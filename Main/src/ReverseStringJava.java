
public class ReverseStringJava {
    public static String reverse(String str) {
        if (str.isEmpty()) {
            return str; 
        }
        return reverse(str.substring(1)) + str.charAt(0);
    }

    public static void main(String[] args) {
        System.out.println(reverse("hello"));
    }
}


// Define class
// Insert recursive method
// main method
// Execution reverse "hello"
// reverse("hello") - reverse("ello") + 'h'
// reverse("ello") - reverse("llo") + 'e'
// reverse("llo") - reverse("lo") + 'l'
// reverse("lo") - reverse("o") + 'l'
// reverse("o") - reverse("") + 'o' 

// in reverse order : 
// "" + "o" - "o"
// "o" + "l" - "ol"
// "ol" + "l" - "oll"
// "oll" + "e" - "olle" 
// "olle" + "h" - "olleh" 
// "olle" + h - "olleh" 
// "olle" + h - "olleh" 





 