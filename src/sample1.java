public class sample1 {
    public static void main(String[] args) {
                int arr[] = {10,20,20,40,50,70,70,70};

                int low = 0;
                int high = arr.length -1;
                int element = 45;
                int result = 0;

                while(low<=high){
                    int mid = (low+high)/2;

                    if(element == arr[mid]){
                        result = mid;
                    }
                    else if(element > arr[mid]){
                        low = mid +1;
                    }
                    else{
                        result = mid;
                        high = mid -1;
                    }
                }
        System.out.println(result);
    }
}
