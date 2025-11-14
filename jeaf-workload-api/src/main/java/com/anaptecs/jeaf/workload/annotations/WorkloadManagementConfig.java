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

import com.anaptecs.jeaf.workload.api.WorkloadManager;

/**
 * Annotation can be used to configure JEAFßs Workload Management.
 */
@Retention(RUNTIME)
@Target(TYPE)
@Documented
public @interface WorkloadManagementConfig {
  /**
   * Attribute defines which workload manager implementation should be used.
   */
  Class<? extends WorkloadManager> workloadManagerImpl();
}
