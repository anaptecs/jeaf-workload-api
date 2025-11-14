/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.api;

/**
 * Interface defines API of a workload error handler. The workload error handler is used to indicate problems during the
 * dispatching of requests
 * 
 * @author JEAF Development Team
 */
public interface WorkloadErrorHandler {
  /**
   * Method is called when JEAF's workload manager rejects a request. What the concrete reaction in such a case is, is
   * highly depending on the concrete environment.
   * 
   * @param pRequestTypeKey Key of the request type that was rejected. The parameter is never null.
   * @param pException Exception containing further information why the request was rejected. The parameter is never
   * null.
   */
  void requestRejected( RequestTypeKey pRequestTypeKey, Exception pException );

  /**
   * Method is called when JEAF's workload manager detects that the maximum latency / waiting time for a request is
   * exceeded.
   * 
   * @param pRequestTypeKey Key of the request type. The parameter is never null.
   * @param pException Exception containing further information. The parameter is never null.
   */
  void maximumLatencyExceeded( RequestTypeKey pRequestTypeKey, Exception pException );
}
