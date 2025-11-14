/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.annotations;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Retention;

/**
 * Annotation defines the so called workload mapping. This mapping defines which pipeline should be used for which
 * request types / endpoints.
 */
@Retention(RUNTIME)
public @interface WorkloadMapping {
  /**
   * Class the contains the configuration of the workload pipeline that should be used.
   */
  Class<?> pipeline();

  /**
   * Group of endpoints that will all use the same workload management as defined here.
   */
  EndpointsGroup endpoints();

  /**
   * Attribute defines the priority of all request that belong to this workload mapping. As default value
   * {@link RequestPriority#MEDIUM} is used. The priority of a request is only relevant in cases where a prioritized
   * queue is used to park requests when all threads are busy.
   * 
   * By default <code>priority</code> is set to <code>RequestPriority.MEDIUM</code>.
   */
  RequestPriority requestPriority() default RequestPriority.MEDIUM;
}
