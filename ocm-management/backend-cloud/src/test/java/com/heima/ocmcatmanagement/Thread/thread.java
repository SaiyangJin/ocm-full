package com.heima.ocmcatmanagement.Thread;

public class thread {
    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
            System.out.println("114514");
        });
        thread.start();
    }
}
