public class Sample2 {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,70,70,70};
        int target = 70;
        int count = 0;

        for (int i = 0; i<arr.length; i++){
            if(arr[i] == target){
                count++;
            }
        }
        System.out.println(count);
    }
}
