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

        //TODO#1 Thread-1 가 resource2의 접근 권한을 획득한 상태에서 resource1의 접근 권한을 대기하고 있습니다.
        Thread thread1 = new Thread(() -> {
            synchronized (resource2) {
                log.debug("{}: locked resource 2", Thread.currentThread().getName() );

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    log.debug(e.getMessage());
                }

                synchronized (resource1) {
                    log.debug("{}: locked resource 1", Thread.currentThread().getName());
                }
            }
        });
        thread1.setName("Thread-1");

        //TODO#2 Thread-2 가 resource1의 접근 권한을 획득한 상태에서 resource2의 접근 권한을 대기하고 있습니다.
        Thread thread2 = new Thread(() -> {
            synchronized (resource1) { // resource1을 먼저 잠금
                log.debug("{}: locked resource 1",Thread.currentThread().getName());

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    log.debug(e.getMessage());
                }

                synchronized (resource2) {
                    log.debug("{}: locked resource 2",Thread.currentThread().getName());
                }
            }
        });
        thread2.setName("Thread-2");
        //t-1 은 resource2 에 대한 lock을 얻고 resource1에 대한 lock을 얻기를 기다리는 중.
        //t-2 는 resource1 에 대한 lock을 얻은 상태이고 resource2에 대한 lock을 얻기를 기다리는 중.

        // 각 스레드가 서로 점유하기를 원하는 자원을 각 스레드가 지니고 있고, 각 스레드가 자원을 양보해주기를 서로 기다리는 상태가 (circular-wait)
        thread1.start();
        thread2.start();
    }


}
