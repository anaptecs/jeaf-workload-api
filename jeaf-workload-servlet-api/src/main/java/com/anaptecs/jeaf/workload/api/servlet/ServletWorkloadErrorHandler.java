/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.api.servlet;

import java.io.IOException;

import javax.servlet.AsyncContext;
import javax.servlet.http.HttpServletResponse;

import com.anaptecs.jeaf.workload.api.RequestTypeKey;
import com.anaptecs.jeaf.workload.api.WorkloadErrorHandler;
import com.anaptecs.jeaf.workload.api.WorkloadMessages;
import com.anaptecs.jeaf.xfun.api.XFun;
import com.anaptecs.jeaf.xfun.api.checks.Check;

/**
 * Class implements an error handler for JEAF's Workload API that can be used in Servlet environments.
 * 
 * @author JEAF Development Team
 */
public class ServletWorkloadErrorHandler implements WorkloadErrorHandler {
  /**
   * Reference top async context from Servlet API. This object can be used to resume the response and notify the client
   * about an error.
   */
  private final AsyncContext asyncContext;

  /**
   * Initialize object
   * 
   * @param pAsyncContext References async context that are used to indicate an error to a client. The parameter must
   * not be null.
   */
  public ServletWorkloadErrorHandler( AsyncContext pAsyncContext ) {
    // Check parameter
    Check.checkInvalidParameterNull(pAsyncContext, "pAsyncContext");

    asyncContext = pAsyncContext;
  }

  /**
   * {@link WorkloadErrorHandler#requestRejected(RequestTypeKey, Exception)}
   */
  @Override
  public void requestRejected( RequestTypeKey pRequestTypeKey, Exception pException ) {
    // Trace exception
    XFun.getTrace().error(WorkloadMessages.MAX_LOAD_LIMIT_REACHED, pException.getMessage());

    // Send SERVICE_UNAVAILABLE (503) to client
    HttpServletResponse lResponse = (HttpServletResponse) asyncContext.getResponse();
    try {
      lResponse.getWriter().write(WorkloadMessages.MAX_LOAD_LIMIT_REACHED_HTTP_RESPONSE.toString());
    }
    catch (IOException e) {
      // Nothing to do as root cause is already in the logs.
    }
    finally {
      lResponse.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
      asyncContext.complete();
    }
  }

  /**
   * {@link WorkloadErrorHandler#maximumLatencyExceeded(RequestTypeKey, Exception)}
   */
  @Override
  public void maximumLatencyExceeded( RequestTypeKey pRequestTypeKey, Exception pException ) {
    // Trace exception
    XFun.getTrace().error(WorkloadMessages.MAX_WAIT_LATENCY_EXCEEDED, pException.getMessage());

    // Send SERVICE_UNAVAILABLE (503) to client
    HttpServletResponse lResponse = (HttpServletResponse) asyncContext.getResponse();
    try {
      lResponse.getWriter().write(pException.getMessage());
    }
    catch (IOException e) {
      // Nothing to do as root cause is already in the logs.
    }
    finally {
      lResponse.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
      asyncContext.complete();
    }
  }
}
