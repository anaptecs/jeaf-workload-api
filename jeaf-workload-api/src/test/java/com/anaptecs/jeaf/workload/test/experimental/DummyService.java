/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.test.experimental;

import java.util.concurrent.TimeUnit;

import com.anaptecs.jeaf.workload.annotations.experimental.LoadMetrics;
import com.anaptecs.jeaf.workload.annotations.experimental.ResponseTimeCategory;
import com.anaptecs.jeaf.workload.annotations.experimental.ThroughputCategory;

public interface DummyService {

  @LoadMetrics(
      // Throughput metrics
      minThroughput = 20,
      maxThroughput = 200,
      meanThroughput = 120,
      throughputCategory = ThroughputCategory.HIGH,

      // Response time metrics
      minResponseTime = 20,
      maxResponseTime = 1000,
      meanResponseTime = 123,
      responseTimeCategory = ResponseTimeCategory.MEDIUM,

      // Time unit of all defined times.
      timeUnit = TimeUnit.MILLISECONDS)

  public int calculate( );

  public String reserveTicket( );

  public String buyTicket( );

  public void printTicket( );
}
