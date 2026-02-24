5
public class GCFCalculator {
    public static int gcd(int a, int b) {
        if (b == 0) {
            return a; 
        }
        return gcd(b, a % b); 
    }

    public static void main(String[] args) {
        System.out.println(gcd(48, 18)); // Output: 6
    }
}

// We use Euclidean Algorithm to find the Greatest Common Divisor(GCD)
// gcd(a,b) = gcd(b, a mod b)
// if b=0, then gcd(a,b) = a)
// recursively [ gcd(b,a%b)]
// defines class
// recursive gcd function 
// main method
// execution gcd(48,18)
// output 6 