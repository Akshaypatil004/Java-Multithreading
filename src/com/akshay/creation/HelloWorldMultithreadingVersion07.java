
/*
    Hello world multithreading versions 
    version 06 ->+method reference , Runnable as target to thread 
    run the code and observe the output 
 */

package com.akshay.creation;

public class HelloWorldMultithreadingVersion07 {
    public static void main(String[] args) {
        var th = new Thread(HelloWorldMultithreadingVersion07::doTask);

        th.start();

        System.out.println("Hello world - main thread");
    }

    public static void doTask() {
        System.out.println("Hello world - " + Thread.currentThread().getName());
    }

}
