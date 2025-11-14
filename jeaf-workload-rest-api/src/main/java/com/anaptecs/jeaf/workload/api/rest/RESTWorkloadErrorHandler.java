/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.api.rest;

import javax.ws.rs.container.AsyncResponse;
import javax.ws.rs.core.Response;

import com.anaptecs.jeaf.workload.api.RequestTypeKey;
import com.anaptecs.jeaf.workload.api.WorkloadErrorHandler;
import com.anaptecs.jeaf.workload.api.WorkloadMessages;
import com.anaptecs.jeaf.xfun.api.XFun;
import com.anaptecs.jeaf.xfun.api.checks.Check;

/**
 * Class implements an error handler for JEAF's Workload API in combination with REST.
 * 
 * @author JEAF Development Team
 */
public class RESTWorkloadErrorHandler implements WorkloadErrorHandler {
  /**
   * Reference top AsyncResponse object from JAX-RS. This object can be used to resume the response and notify the
   * client about an error.
   */
  private final AsyncResponse asyncResponse;

  /**
   * Initialize object
   * 
   * @param pAsyncResponse References to JAX-RS classes that are used to indicate an error to a REST client. The
   * parameter must not be null.
   */
  public RESTWorkloadErrorHandler( AsyncResponse pAsyncResponse ) {
    // Check parameter
    Check.checkInvalidParameterNull(pAsyncResponse, "pAsyncResponse");

    asyncResponse = pAsyncResponse;
  }

  /**
   * {@link WorkloadErrorHandler#requestRejected(RequestTypeKey, Exception)}
   */
  @Override
  public void requestRejected( RequestTypeKey pRequestTypeKey, Exception pException ) {
    // Trace exception
    XFun.getTrace().error(WorkloadMessages.MAX_LOAD_LIMIT_REACHED, pException.getMessage());

    // Send SERVICE_UNAVAILABLE (503) to client
    Response lResponse = Response.status(Response.Status.SERVICE_UNAVAILABLE)
        .entity(WorkloadMessages.MAX_LOAD_LIMIT_REACHED_HTTP_RESPONSE.toString()).build();
    asyncResponse.resume(lResponse);
  }

  /**
   * {@link WorkloadErrorHandler#maximumLatencyExceeded(RequestTypeKey, Exception)}
   */
  @Override
  public void maximumLatencyExceeded( RequestTypeKey pRequestTypeKey, Exception pException ) {
    // Trace exception
    XFun.getTrace().error(pException.getMessage());

    // Send SERVICE_UNAVAILABLE (503) to client
    Response lResponse = Response.status(Response.Status.SERVICE_UNAVAILABLE).entity(pException.getMessage()).build();
    asyncResponse.resume(lResponse);
  }
}
