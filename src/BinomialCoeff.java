public class BinomialCoeff {
    static int factorial(int a){
        int result =1;
        for (int i = 1;i<=a;i++){
            result = result* i;
        }
     return result;
    }

    static int binoCoeff(int n,int r){
        int fact_n = factorial(n);
        int fac_r = factorial(r);
        int fac_nmr = factorial(n-r);

        int bino_result = fact_n / (fac_r*fac_nmr);

        return bino_result;
    }
    public static void main(String[] args) {
        int a = 5;
        System.out.println(binoCoeff(5,2));
    }
}
