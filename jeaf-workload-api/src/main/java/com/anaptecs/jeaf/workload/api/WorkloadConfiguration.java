/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.api;

import java.lang.annotation.Annotation;
import java.util.List;

import com.anaptecs.jeaf.workload.annotations.WorkloadManagementConfig;
import com.anaptecs.jeaf.xfun.api.config.AnnotationBasedConfiguration;

/**
 * Class is responsible to resolve the configuration for the workload management.
 * 
 * @author JEAF Development Team
 */
public class WorkloadConfiguration extends AnnotationBasedConfiguration<WorkloadManagementConfig> {
  /**
   * Constant for name of the class with the default workload configuration.
   */
  public static final String DEFAULT_WORKLOAD_CONFIGURATION_CLASS =
      "com.anaptecs.jeaf.workload.impl.DefaultWorkloadConfiguration";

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
  public WorkloadConfiguration( String pConfigurationResourceName, String pConfigurationBasePackagePath,
      boolean pExceptionOnError ) {
    // Call super class constructor, that's it.
    super(pConfigurationResourceName, pConfigurationBasePackagePath, pExceptionOnError);
  }

  @Override
  protected Class<WorkloadManagementConfig> getAnnotationClass( ) {
    return WorkloadManagementConfig.class;
  }

  @Override
  protected String getDefaultConfigurationClass( ) {
    return DEFAULT_WORKLOAD_CONFIGURATION_CLASS;
  }

  @Override
  public WorkloadManagementConfig getEmptyConfiguration( ) {
    return new WorkloadManagementConfig() {

      @Override
      public Class<? extends Annotation> annotationType( ) {
        return WorkloadManagementConfig.class;
      }

      @Override
      public Class<? extends WorkloadManager> workloadManagerImpl( ) {
        return null;
      }
    };
  }

  @Override
  public List<String> checkCustomConfiguration( WorkloadManagementConfig pCustomConfiguration ) {
    // Nothing to do.
    return null;
  }

  /**
   * Method returns a new instance of the configured workload manager implementation.
   * 
   * @return WorkloadManager New instance of the configured workload manager.
   */
  public WorkloadManager getWorkloadManager( ) {
    return this.newInstance(theConfig.workloadManagerImpl(), true);
  }
}
