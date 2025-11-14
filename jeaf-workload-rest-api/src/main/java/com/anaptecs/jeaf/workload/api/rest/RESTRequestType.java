/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.api.rest;

import com.anaptecs.jeaf.workload.api.RequestType;
import com.anaptecs.jeaf.workload.api.RequestTypeKey;
import com.anaptecs.jeaf.xfun.api.checks.Check;

/**
 * Class represents a REST request type.
 * 
 * @author JEAF Development Team
 */
public class RESTRequestType implements RequestType {
  /**
   * Key that can be used to identify this request type. The attribute is never null.
   */
  private final RequestTypeKey requestKey;

  /**
   * URL of the endpoint of this request type. The attribute is never null.
   */
  private final String requestURI;

  /**
   * HTTP method that is associated with this request type. The attribute is never null.
   */
  private final String httpMethod;

  /**
   * Initialize object.
   * 
   * @param pRequestURI URI of the request. The parameter must not be null.
   * @param pHttpMethod HTTP method of the request type. The parameter must not be null.
   */
  public RESTRequestType( String pRequestURI, String pHttpMethod ) {
    // Check parameters
    Check.checkInvalidParameterNull(pRequestURI, "pRequestURI");
    Check.checkInvalidParameterNull(pHttpMethod, "pHttpMethod");

    // Create request type key from the passed parameters.
    requestKey = new RESTRequestTypeKey(pRequestURI, pHttpMethod);
    requestURI = pRequestURI;
    httpMethod = pHttpMethod;
  }

  /**
   * Method returns the key that can be used to identify this request type.
   * 
   * @return {@link RequestTypeKey} Key for this type of request. The method never returns null.
   */
  @Override
  public RequestTypeKey getRequestKey( ) {
    return requestKey;
  }

  /**
   * Endpoint URL that belongs to this REST request type.
   * 
   * @return String Endpoint URL of this request type. The method never returns null.
   */
  public String getRequestURI( ) {
    return requestURI;
  }

  /**
   * Method return HTTP method that belongs to this request type.
   * 
   * @return String HTTP method that belongs to this request type.
   */
  public String getHTTPMethod( ) {
    return httpMethod;
  }

  /**
   * Method implements hash code according to definitions of class {@link Object#hashCode()}
   */
  @Override
  public int hashCode( ) {
    return requestKey.hashCode();
  }

  /**
   * Method implements equals according to definitions of class {@link Object#equals(Object)}
   */
  @Override
  public boolean equals( Object pObject ) {
    boolean lEquals;
    if (pObject instanceof RESTRequestType) {
      RESTRequestType lRequestType = (RESTRequestType) pObject;
      lEquals = requestKey.equals(lRequestType.requestKey);
    }
    else {
      lEquals = false;
    }
    return lEquals;
  }
}
