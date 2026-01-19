package org.example;

import java.util.Arrays;


class Tuple{
    int a, b;

    public Tuple(int a, int b) {
        this.a = a;
        this.b = b;
    }


    @Override
    public String toString() {
        return "Tuple{" +
                "a=" + a +
                ", b=" + b +
                '}';
    }
}

public class Trial {
    public static void main(String[] args) {
        Tuple[] arr = new Tuple[4];
        arr[0] = new Tuple(10, 11);
        arr[1] = new Tuple(20, 11);
        arr[2] = new Tuple(100, 5);
        arr[3] = new Tuple(5, 100);
        Arrays.sort(arr, (o1, o2) -> {
            if(o1.b != o2.b){
                return o1.b - o2.b;
            }else{
                return o1.a - o2.a;
            }
        });
        for(int i=0; i<4; i++){
            System.out.println(arr[i].toString());
        }
    }
}
