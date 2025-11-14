/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.annotations.experimental;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.concurrent.TimeUnit;

/**
 * Annotation defines all the possible values that can be used to define the load metrics for a service or service
 * method. The Attributes define expectations about the behavior of a service or service method.
 * 
 * @author JEAF Development Team
 */
@Retention(value = RetentionPolicy.RUNTIME)
@Target(value = { ElementType.METHOD, ElementType.TYPE })
public @interface LoadMetrics {
  /**
   * In alternative to providing concrete response time expectations its also possible to provide rough estimations.
   * 
   * By default <code>responseTimeCategory</code> is set to <code>ResponseTimeCategory.UNKNOWN</code>.
   */
  ResponseTimeCategory responseTimeCategory() default ResponseTimeCategory.UNKNOWN;

  /**
   * Minimum response time that is expected.
   * 
   * By default <code>minResponseTime</code> is disabled.
   */
  int minResponseTime() default -1;

  /**
   * Maximum response time that is expected.
   * 
   * By default <code>maxResponseTime</code> is disabled.
   */
  int maxResponseTime() default -1;

  /**
   * Average response time that is expected.
   * 
   * By default <code>meanResponseTime</code> is disabled.
   */
  int meanResponseTime() default -1;

  /**
   * In alternative to providing concrete throughput expectations its also possible to provide rough estimations.
   * 
   * By default <code>throughputCategory</code> is set to <code>ThroughputCategory.UNKNOWN</code>.
   */
  ThroughputCategory throughputCategory() default ThroughputCategory.UNKNOWN;

  /**
   * Minimum amount of requests that is requested.
   * 
   * By default <code>minThroughput</code> is disabled.
   */
  int minThroughput() default -1;

  /**
   * Average amount of request that is expected.
   * 
   * By default <code>meanThroughput</code> is disabled.
   */
  int meanThroughput() default -1;

  /**
   * Maximum amount of request that is expected (peak).
   * 
   * By default <code>maxThroughput</code> is disabled.
   */
  int maxThroughput() default -1;

  /**
   * Time unit that is used for all time values. Default is {@link TimeUnit#MILLISECONDS}
   * 
   * By default <code>timeUnit</code> is set to TimeUnit.MILLISECONDS.
   */
  TimeUnit timeUnit() default TimeUnit.MILLISECONDS;
}
