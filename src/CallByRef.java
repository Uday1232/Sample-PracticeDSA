public class CallByRef {
        static void change(int[] a) {
            a[0] = 99;  // going to the address and modifying the house
        }

        public static void main(String[] args) {
            int[] arr = {1, 2, 3};

            System.out.println(arr[0]);  // 1
            change(arr);                 // passing the address
            System.out.println(arr[0]);  // 99 ✅ original array changed!
        }
}
