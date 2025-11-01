package com.example.demo.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class BooksScheduler {
// Runs every 24 hours at midnight
//@Scheduled(cron = "0 0 0 * * ?")
// Runs every 5 seconds
//@Scheduled(fixedRate = 5000)
public void printDailyMessage()
{
   System.out.println("This IS a scheduled message for books");	
}
// Runs 5 seconds after the previous execution finishes
//@Scheduled(fixedDelay = 5000)  // 5000ms = 5 seconds
public void printMessageWithDelay() {
    System.out.println("⌛ Message printed 5 seconds after previous execution: Hello!");
}

//initialDelay → waits X milliseconds before the first run.
//fixedDelay → waits X milliseconds after the previous run finishes.

// initialDelay = 10000ms (10s), fixedDelay = 5000ms (5s)
//@Scheduled(fixedDelay = 5000, initialDelay = 10000)
public void printMessageWithInitialDelay() {
    System.out.println("⌛ Message printed with initial delay of 10 seconds, then every 5 seconds: Hello!");
}

}
