package Revision;

public class InsertionInArray {
    public static void main(String[] args) {
        int arr [] = {10,20,30,40,50};

        int element = 25;
        int position = 2;
        int newArr[] = new int[arr.length + 1];

        for (int i = 0; i<position;i++){
            newArr[i]=arr[i];
        }
        newArr[position]=element;

        for (int i = position;i< arr.length;i++){
            newArr[i+1]=arr[i];
        }

        for (int no : newArr){
            System.out.print(no+" ");
        }
    }
}
