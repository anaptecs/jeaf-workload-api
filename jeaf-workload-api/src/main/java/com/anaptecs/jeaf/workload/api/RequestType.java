/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.api;

/**
 * Interface describes an abstract view for all kinds of request that can be handled by JEAF's Workload Management.
 * 
 * @author JEAF Development Team
 */
public interface RequestType {
  /**
   * Method returns a so called request type key. This key can be used to identify the type of a request e.g. a specific
   * REST operation. The request type key will be used by the workload management to dispatch a certain request to the
   * best fitting pipeline according to the configuration.
   * 
   * @return {@link RequestTypeKey} Key for the type of request. The method must not return null.
   */
  RequestTypeKey getRequestKey( );
}
