/*
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 * + Copyright 2024. NHN Academy Corp. All rights reserved.
 * + * While every precaution has been taken in the preparation of this resource,  assumes no
 * + responsibility for errors or omissions, or for damages resulting from the use of the information
 * + contained herein
 * + No part of this resource may be reproduced, stored in a retrieval system, or transmitted, in any
 * + form or by any means, electronic, mechanical, photocopying, recording, or otherwise, without the
 * + prior written permission.
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 */

package com.nhnacademy.thread;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Counter {
    private final long countMaxSize;
    private long count;

    public Counter(long countMaxSize) {
        //TODO#1 countMaxSize < 0 작다면 IllegalArgumentException 예외가 발생 합니다.

        //TODO#2 this.countMaxSize 초기화 합니다.

        //TODO#3 this.count 값을 0으로 초기화 합니다.
        if(countMaxSize < 0){
            throw new IllegalArgumentException("0보다 작은게 말이안됨");
        }
        this.countMaxSize = countMaxSize;
        this.count = 0;

    }

    public void run() {
        do {

            /*TODO#4 1초 간격 으로 count++ 됩니다.
              Thread.sleep method를 사용하세요.
              https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Thread.html#sleep(java.time.Duration)
            */

            count++;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            //Thread.sleep() 호출시 running -> blocked, 그리고 1초 뒤에 InterruptedException 을 통해 다시 count++이 실행되도록 interrupt 발생
            // interrupt 발생시 blocked -> ready로  ready 큐를 확인해서 우선순위가 제일 높으면 다시 ready -> running.

            /*TODO#5 count 출력
                name:{Thread name}, count:{count 변수}
                Thread name : Thread.currentThread().getName();
                ex) name:my-thread, count:1
             */;
             Thread.currentThread().setName("My-Thread");
            System.out.println("Thread Name : " + Thread.currentThread().getName());
            System.out.println("count : " + count);

        }while (count<countMaxSize);
    }

    public static void main(String[] args) {
        Counter counter = new Counter(10);
        counter.run();
    }
}
