/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.annotations;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.concurrent.TimeUnit;

/**
 * Annotation can be used to configure static workload management for a specific type of request.
 */
@Retention(RUNTIME)
@Target(TYPE)
@Documented
public @interface StaticWorkloadConfig {
  /**
   * Maximum time for the execution of requests in the defined {@link #timeUnit}. If execution of requests takes longer
   * than defined then they will be interrupted (longer in terms of plain execution time without waiting until the
   * request is taken from the queue and processed). s By default <code>maxExecutionTime</code> is disabled.
   */
  int maxExecutionTime() default -1;

  /**
   * Maximum latency in the defined {@link #timeUnit} that is accepted due to queuing of requests. If the defined
   * maximum time is exceeded then the request will be rejected. This value is similar to a connection wait timeout for
   * JDBC connections.
   * 
   * By default <code>maxLatency</code> is disabled.
   */
  int maxLatency() default -1;

  /**
   * Maximum latency that is accepted due to queuing of request. The percentage is relative to
   * {@link #maxExecutionTime()}. Valid values are within the following range 0 <= maxLatencyPercent <= 100.
   * 
   * <code>-1</code> indicates that no percentage should be used, which also is the default. This value also requires
   * that {@link #maxExecutionTime()} is set.
   * 
   * By default <code>maxLatencyPercent</code> is disabled.
   */
  int maxLatencyPercent() default -1;

  /**
   * Time unit that is used for all time values. Default is {@link TimeUnit#MILLISECONDS}
   * 
   * By default <code>timeUnit</code> is set to TimeUnit.MILLISECONDS.
   */
  TimeUnit timeUnit() default TimeUnit.MILLISECONDS;

  /**
   * Attribute defines which pipeline should be used for the defined endpoints.
   */
  WorkloadMapping workloadMapping();
}
