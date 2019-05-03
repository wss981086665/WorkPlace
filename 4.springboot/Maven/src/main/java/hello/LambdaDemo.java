package hello;

import java.util.Arrays;

import static java.util.Arrays.stream;

public class LambdaDemo {

    static int[] arr = {1,2,3,4,5,7,8,9,100};

    public static void main(String[] args){

        Arrays.stream(arr).map(x->x*5).forEach(System.out::println);

    }

}
