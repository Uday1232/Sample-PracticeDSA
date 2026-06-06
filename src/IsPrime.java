public class IsPrime {
    static boolean isPrime(int num){
        boolean result = true;
        for (int i =2;i< Math.sqrt(num); i++){
            if (num % i == 0){
                result = false;
                break;
            }else {
                result = true;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 6;

        System.out.println(isPrime(n));
    }
}
