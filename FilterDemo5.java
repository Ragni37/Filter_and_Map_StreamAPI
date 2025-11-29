package Day_02_Filter_Map;

//WAP to filter all the prime number from the given array

import java.util.Arrays;

public class FilterDemo5 {
    public static void main(String[] args) {

        int [] number = {2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 13};

        int [] primeNumber = Arrays.stream(number)
                .filter(FilterDemo5::isPrime)
                .toArray();

        System.out.println("Prime Number: "+Arrays.toString(primeNumber));
    }

    private static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }
        for (int i = 2; i<=Math.sqrt(num); i++){
            if (num%i==0){
                return false;
            }
        }
        return true;

    }
}
