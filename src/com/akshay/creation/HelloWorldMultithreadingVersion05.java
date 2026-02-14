
/*
    Hello world multithreading versions 
    version 05 -> by using Thread class constructor by passing Runnable lambda as target
    run the code and observe the output 
 */
package com.akshay.creation;

public class HelloWorldMultithreadingVersion05 {
    public static void main(String[] args) {
        // Thread creation 
        var th1 = new Thread(()-> System.out.println("Hello World -> " + Thread.currentThread().getName()
        ),"Thread 1");


        // Thread start
        th1.start();

        // main thread 
        System.out.println("Hello world - main thread");

    }

}
