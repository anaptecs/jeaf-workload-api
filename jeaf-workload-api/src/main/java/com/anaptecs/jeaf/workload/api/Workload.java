/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.api;

import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.trace.Trace;
import com.anaptecs.jeaf.xfun.fallback.trace.FallbackTraceProviderImpl;

/**
 * Class is the entry point to JEAF's workload Management and can be used the resolve the current instance of the
 * workload manager.
 * 
 * @author JEAF Development Team
 */
public class Workload {
  /**
   * Configuration base path for all configuration files of JEAF's Workload Management.
   */
  public static final String WORKLOAD_BASE_PATH = "META-INF/JEAF/Workload";

  /**
   * Name of the resource that contains the names of the classes with the @WorkloadManagementConfig annotation.
   */
  public static final String WORKLOAD_MANAGER_RESOURCE_NAME = "WorkloadManager";

  /**
   * Path of the resource that contains the names of the classes with the @WorkloadManagementConfig annotation.
   */
  public static final String WORKLOAD_MANAGER_RESOURCE_PATH = WORKLOAD_BASE_PATH + "/" + WORKLOAD_MANAGER_RESOURCE_NAME;

  /**
   * Name of the resource that contains the names of the classes with the @PipelineConfig annotation.
   */
  public static final String PIPELINES_RESOURCE_NAME = "PipelineConfigs";

  /**
   * Path of the resource that contains the names of the classes with the @PipelineConfig annotation.
   */
  public static final String PIPELINES_RESOURCE_PATH = WORKLOAD_BASE_PATH + "/" + PIPELINES_RESOURCE_NAME;

  /**
   * Name of the resource that contains the names of the classes with the @StaticWorkload annotation.
   */
  public static final String STATIC_WORKLOADS_RESOURCE_NAME = "StaticWorkloads";

  /**
   * Path of the resource that contains the names of the classes with the @StaticWorkload annotation.
   */
  public static final String STATIC_WORKLOADS_RESOURCE_PATH = WORKLOAD_BASE_PATH + "/" + STATIC_WORKLOADS_RESOURCE_NAME;

  /**
   * Name of the resource that contains the names of the classes with the @ElasticWorkloads annotation.
   */
  public static final String ELASTIC_WORKLOADS_RESOURCE_NAME = "ElasticWorkloads";

  /**
   * Path of the resource that contains the names of the classes with the @ElasticWorkloads annotation.
   */
  public static final String ELASTIC_WORKLOADS_RESOURCE_PATH =
      WORKLOAD_BASE_PATH + "/" + ELASTIC_WORKLOADS_RESOURCE_NAME;

  /**
   * Only instance of this class.
   */
  private static final Workload INSTANCE;

  static {
    try {
      INSTANCE = new Workload();
    }
    catch (RuntimeException e) {
      Trace lTrace = FallbackTraceProviderImpl.EMERGENCY_TRACE;
      lTrace.fatal(
          "Caught exception during JEAF Workload Management initialization. Most likely this is caused by some missing configuration file or problems with your classpath.");
      lTrace.fatal(e);
      throw e;
    }
  }

  /**
   * Reference to configured implementation of the workload manager.
   */
  private final WorkloadManager workloadManager;

  /**
   * Initialize object. During initialization the configured workload manager will be created.
   */
  private Workload( ) {
    this(WORKLOAD_MANAGER_RESOURCE_NAME, WORKLOAD_BASE_PATH, true);
  }

  /**
   * Initialize object.
   * 
   * @param pConfigurationResourceName Name of the resource where the configuration for this class should be reed from.
   * The parameter must not be null.
   * @param pConfigurationBasePackagePath Path under which the file should be found in the classpath. The parameter may
   * be null.
   * @param pExceptionOnError If parameter is set to true then an exception will be thrown in case of configuration
   * errors.
   */
  public Workload( String pConfigurationResourceName, String pConfigurationBasePackagePath,
      boolean pExceptionOnError ) {

    // Check parameters
    Check.checkInvalidParameterNull(pConfigurationResourceName, "pConfigurationResourceName");
    Check.checkInvalidParameterNull(pConfigurationBasePackagePath, "pConfigurationBasePackagePath");

    // Resolve workload manager that should be used from configuration.
    WorkloadConfiguration lConfiguration =
        new WorkloadConfiguration(pConfigurationResourceName, pConfigurationBasePackagePath, true);
    workloadManager = lConfiguration.getWorkloadManager();
  }

  /**
   * Method returns the workload manager that is configured for the current environment.
   * 
   * @return WorkloadManager workload manager for the current environment. The method never returns null.
   */
  public static WorkloadManager getWorkloadManager( ) {
    return INSTANCE.workloadManager;
  }
}
