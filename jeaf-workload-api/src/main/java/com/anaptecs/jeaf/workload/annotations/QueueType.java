/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.annotations;

/**
 * JEAF's Workload Management supports several types of queues that are used when request can not be processed
 * immediately. The type of the used queue can be configured using this enumeration.
 */
public enum QueueType {
  /**
   * Request should not be queued if the can not be processed. This will case that all requests that can not be executed
   * Immediately will be rejected.
   */
  NOT_QUEUED,

  /**
   * Simple first in first out queuing mechanism. The maximum size of the queue can be configured through the individual
   * pipelines.
   */
  FIFO,

  /**
   * Prioritized queue. In this queue prioritization will be the first criteria to decide which request will be executed
   * next.
   */
  PRIORIZED,

  /**
   * This queuing mechanism still takes care about priorities but in addition also request with lower priority will get
   * some time to be executed.
   */
  FAIR_WEIGHTED;
}
