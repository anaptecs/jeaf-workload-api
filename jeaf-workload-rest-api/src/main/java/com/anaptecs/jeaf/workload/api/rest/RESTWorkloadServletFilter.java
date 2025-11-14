/**
 * Copyright 2004 - 2022 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.api.rest;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.anaptecs.jeaf.workload.api.Workload;
import com.anaptecs.jeaf.workload.api.WorkloadMessages;
import com.anaptecs.jeaf.xfun.api.XFun;
import com.anaptecs.jeaf.xfun.api.checks.Assert;

/**
 * Class implements a servlet filter that can be used to implement an early rejection policy for REST requests. The
 * basic idea behind this filter is, that parsing content of a request and creating the appropriate Java objects is a
 * very expensive operation. So if we are in an overload scenario we should try to avoid such expensive operations. This
 * filter checks before the request is processed if the system most likely will have enough resources to process it. If
 * not the request will be rejected already here.
 * 
 * When using this filter please make sure that you only configure it for paths that make use of JEAF Workload
 * Management, otherwise it might lead to strange behavior as requests are rejected and the reason seams to be unclear.
 * 
 * @author JEAF Development Team
 */
@WebFilter(asyncSupported = true)
public class RESTWorkloadServletFilter implements Filter {
  static {
    XFun.getTrace().info(RESTWorkloadServletFilter.class.getName() + " loaded.");
  }

  /**
   * Method checks if the pipeline that will be used to execute the request will have enough resources. If not the
   * request will be rejected.
   */
  @Override
  public void doFilter( ServletRequest pRequest, ServletResponse pResponse, FilterChain pChain )
    throws IOException, ServletException {

    // Check if pipeline that will execute the request is overloaded. If so then the request will be rejected already
    // now.
    if (this.isPipelineOverloaded(pRequest)) {
      // Reject request and set 503 status code as response to indicate overload situation
      HttpServletResponse lHttpServletResponse = (HttpServletResponse) pResponse;
      lHttpServletResponse.getWriter().write(WorkloadMessages.PIPELINE_OVERLOADED.toString());
      lHttpServletResponse.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
    }
    else {
      pChain.doFilter(pRequest, pResponse);
    }
  }

  /**
   * Method checks if the pipeline associated with the request is overloaded or not.
   * 
   * @param pRequest Received request. The parameter must not be null.
   * @return
   */
  private boolean isPipelineOverloaded( ServletRequest pRequest ) {
    // Check parameter.
    Assert.assertNotNull(pRequest, "pRequest");

    // JEAF Workload Management is only able to process http requests. This means that all non http request will not be
    // check for overload.
    boolean lPipelineOverloaded;
    if (pRequest instanceof HttpServletRequest) {
      // Resolve request type of the REST request
      HttpServletRequest lHttpRequest = (HttpServletRequest) pRequest;
      String lEndpointURL = lHttpRequest.getServletPath() + lHttpRequest.getPathInfo();
      RESTRequestType lRequestInfo = new RESTRequestType(lEndpointURL, lHttpRequest.getMethod());

      // Check if request is configured to be processed asynchronously.
      lPipelineOverloaded = Workload.getWorkloadManager().isPipelineOverloaded(lRequestInfo);
    }
    // There is no overload detection for non http requests
    else {
      lPipelineOverloaded = false;
    }
    return lPipelineOverloaded;
  }

  @Override
  public void init( FilterConfig pFilterConfig ) throws ServletException {
    // Nothing to do.
  }

  @Override
  public void destroy( ) {
    // Nothing to do.
  }
}
