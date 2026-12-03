package com.jibi.service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/** The type Busy service. */
@Service
@Slf4j
public class BusyService {

  private static final long SLOT_MILLIS = 100L;
  private static final int CORES = Runtime.getRuntime().availableProcessors();

  /**
   * Run in all processors.
   *
   * @param percentage the percentage
   * @param seconds the seconds
   */
  public void runInAllProcessors(int percentage, int seconds) {
    ExecutorService executor = Executors.newFixedThreadPool(CORES);
    log.debug("Running {} percentage for {} seconds in {} processors", percentage, seconds, CORES);
    for (int iCount = 0; iCount < CORES; iCount++) {
      executor.execute(new BusyProcessor(percentage, seconds));
    }
    executor.shutdown();
    try {
      executor.awaitTermination(seconds, TimeUnit.SECONDS);
    } catch (InterruptedException interruptedException) {
      log.warn("Processor threads not stopped", interruptedException);
    }
  }

  /**
   * Run in single processor.
   *
   * @param percentage the percentage
   * @param seconds the seconds
   */
  public void runInSingleProcessor(int percentage, int seconds) {
    new BusyProcessor(percentage, seconds).run();
  }

  /** The type Busy Processor. */
  private static class BusyProcessor implements Runnable {
    private int percentage;
    private int seconds;

    /**
     * Instantiates a new Busy processor.
     *
     * @param percentage the percentage
     * @param seconds the seconds
     */
    public BusyProcessor(int percentage, int seconds) {
      this.percentage = percentage;
      this.seconds = seconds;
    }

    /** Run processor. */
    @Override
    public void run() {
      if (seconds <= 0) {
        return;
      }
      int clampedPercentage = Math.max(0, Math.min(100, percentage));
      long runSlotMillis = clampedPercentage * SLOT_MILLIS / 100;
      long idleSlotMillis = SLOT_MILLIS - runSlotMillis;
      long endTimeMillis = System.currentTimeMillis() + seconds * 1000L;

      while (System.currentTimeMillis() < endTimeMillis) {
        long startTime = System.currentTimeMillis();
        long busyEndTime = Math.min(startTime + runSlotMillis, endTimeMillis);
        long currentTime = startTime;
        while (currentTime < busyEndTime) {
          currentTime = System.currentTimeMillis();
        }
        long remainingMillis = endTimeMillis - System.currentTimeMillis();
        if (idleSlotMillis > 0 && remainingMillis > 0) {
          try {
            Thread.sleep(Math.min(idleSlotMillis, remainingMillis));
          } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            log.warn("Thread is interrupted", interruptedException);
            return;
          }
        }
      }
    }
  }
}
