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

package com.nhnacademy;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class App {

    private static final Object resource1 = new Object();
    private static final Object resource2 = new Object();

    public static void main(String[] args) {

        // TODO#1 Thread-1 가 resource1의 접근 권한을 획득하기 위해 대기 합니다.
        Thread thread1 = new Thread(() -> {
            synchronized (resource1) { //thread-1 은 resource1을 접근하기 위해 대기 상태.
                log.debug("{}: locked resource 1", Thread.currentThread().getName());

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    log.debug(e.getMessage());
                }
            }
        });
        thread1.setName("Thread-1");

        // TODO#2 Thread-2 가 resource1의 접근 권한을 획득한 상태에서 resource2의 접근 권한을 대기하고 있습니다.
        Thread thread2 = new Thread(() -> {
            synchronized (resource1) { // resource1을 먼저 잠금
                log.debug("{}: locked resource 1", Thread.currentThread().getName());

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    log.debug(e.getMessage());
                }
                synchronized (resource2) {
                    log.debug("{}: locked resource 2", Thread.currentThread().getName());
                }
            }
        });
        thread2.setName("Thread-2");
        // 현재 Thread1 은 resource1에 대한 자원을 얻기 위해 대기중. 그런 와중 thread2가 먼저 resource1을 lock 했고, resource2에 대한 자원을 얻기를 대기.

        // TODO#3 Thread-3 가 resource2의 접근 권한을 획득합니다.
        Thread thread3 = new Thread(() -> {
            synchronized (resource2) { // resource2을 먼저 잠금
                log.debug("{}: locked resource 2", Thread.currentThread().getName());

                try {
                    while (true) {
                        Thread.sleep(1000);
                    }
                } catch (InterruptedException e) {
                    log.debug(e.getMessage());
                }
            }
        });
        thread3.setName("Thread-3");
        //thread3는 resource2를 얻고 lock.
        // thread-1 -> resource1에 대해 대기중.
        // thread-2 -> resource1을 lock. resource2에 대해 대기중.
        // thread-3 -> resource2를 lock.
        // t-3가 resource2를 lock ==> t-2는 resource2에 대해 계속 대기.(resource1에 대한 lock을 풀지 않음), 따라서 t-1은 계속 대기.
        // t-1 은 resource1에 대해 계속 대기, t2는 resource2에 대해 계속 대기 -> Deadlock(hold and wait)

        try {
            thread3.start();
            Thread.sleep(1000);
            thread2.start();
            Thread.sleep(1000);
            thread1.start();
        } catch (InterruptedException e) {
            log.debug(e.getMessage());
        }
    }

}
