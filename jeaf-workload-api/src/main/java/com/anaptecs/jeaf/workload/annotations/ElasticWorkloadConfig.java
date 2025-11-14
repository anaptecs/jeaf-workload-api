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

/**
 * Annotation defines the configuration for JEAF's elastic workload management. In general we distinguish between static
 * and elastic workload management.
 * <p/>
 * The static workload management uses predefined rules to balance the load within one pipeline.
 * <p/>
 * When using elastic workload management then then priorities of the requests within a pipeline is management
 * dynamically.
 */
@Retention(RUNTIME)
@Target(TYPE)
@Documented
public @interface ElasticWorkloadConfig {
  /**
   * Attribute defines which pipeline should be used for the defined endpoints.
   */
  WorkloadMapping workloadMapping();
}
