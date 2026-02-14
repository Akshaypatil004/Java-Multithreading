
/*
    Hello world multithreading versions 
    version 02 -> Through Thread class ( anonymous subclass)
    run the code and observe the output 
 */
package com.akshay.helloworld;

public class HelloWorldMultithreadingVersion02 {
    public static void main(String[] args) {
        // create anonymous subclass of Thread class
        new Thread() {
            @Override
            public void run() {
                for (int i = 0; i < 50; i++) {
                    System.out.println("Hello World -> Thread Anonymous subclass");
                }
            }

        }.start();

        for (int i = 0; i < 50; i++) {
            System.out.println("Hello World -> main thread");
        }

    }

}
