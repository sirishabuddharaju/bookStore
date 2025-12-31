package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.serviceimpl.EmailService;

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

@Autowired
private EmailService emailService;

// Cron expression → second minute hour day month weekday
// "0 0 0 * * *" = Every day at 00:00:00 (midnight)
//@Scheduled(cron = "0 0 0 * * *")
@Scheduled(cron = "0 29 16 * * *")


public void sendDailyReport() {
    emailService.sendEmail(
        "varmasirisha382@gmail.com",
        "Daily Report",
        "I have completed my Today's Task."
    );
}
}
