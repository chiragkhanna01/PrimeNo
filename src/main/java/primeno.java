
public class primeno {

    // Method to check prime
    public static boolean isPrime(int num) {
        if (num <= 1) return false; // 0 and 1 are not prime
        if (num == 2) return true;  // 2 is prime
        if (num % 2 == 0) return false; // even numbers > 2 are not prime

        for (int i = 3; i <= Math.sqrt(num); i += 2) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // Main method
    public static void main(String[] args) {
        int number = 29; // Change this number to test
        if (isPrime(number)) {
            System.out.println(number + " is a Prime Number");
        } else {
            System.out.println(number + " is NOT a Prime Number");
        }
    }
}
