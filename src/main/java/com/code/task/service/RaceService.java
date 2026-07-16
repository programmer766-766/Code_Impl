package com.code.task.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class RaceService {

    private static int count=0;
    private static final Logger logger= LoggerFactory.getLogger(RaceService.class);
    private synchronized void increaseCount() {
        for (int i = 1; i <= 1000000; i++) {
            count++;
        }
    }



    public void occursRace() throws InterruptedException {
        //creating 2 threads
        Thread t1=new Thread(this::increaseCount);
        Thread t2=new Thread(this::increaseCount);

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println(count);
    }
}
