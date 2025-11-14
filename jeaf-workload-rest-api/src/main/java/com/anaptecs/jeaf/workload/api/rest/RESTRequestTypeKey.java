/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.api.rest;

import com.anaptecs.jeaf.workload.api.RequestTypeKey;
import com.anaptecs.jeaf.xfun.api.checks.Check;

/**
 * Class implements a request type key for REST requests. This class supports reducing the key by first removing the
 * http method and shortening the endpoint URL afterwards.
 * 
 * @author JEAF Development Team
 */
public class RESTRequestTypeKey implements RequestTypeKey {
  /**
   * URI of the request. The attribute is never null.
   */
  private final String requestURI;

  /**
   * HTTP method that is used to execute the REST request. The attribute may be null.
   */
  private final String httpMethod;

  /**
   * Key that was generated using {@link #requestURI} and {@link #httpMethod}. The attribute is never null.
   */
  private final String key;

  /**
   * Initialize object
   * 
   * @param pRequestURI URI of the request. The parameter must not be null.
   * @param pHttpMethod HTTP method of the request type. The parameter may be null.
   */
  public RESTRequestTypeKey( String pRequestURI, String pHttpMethod ) {
    // Check parameters
    Check.checkInvalidParameterNull(pRequestURI, "pRequestURI");

    // Take over parameters.
    requestURI = pRequestURI;
    httpMethod = pHttpMethod;

    // Build key.
    StringBuilder lStringBuilder = new StringBuilder();
    lStringBuilder.append(pRequestURI);
    if (httpMethod != null) {
      lStringBuilder.append(" (").append(pHttpMethod).append(')');
    }
    key = lStringBuilder.toString();
  }

  /**
   * Method returns a string representation of this key.
   * 
   * @return {@link String} String representation of this key. The method never returns null.
   */
  @Override
  public String getKey( ) {
    return key;
  }

  /**
   * Method reduces this key. In a first approach the http method will be removed. In a second stage the endpoint URL
   * will be shortened as long as possible.
   * 
   * @return {@link RequestTypeKey} Reduced request type key or null if the key can not be reduced further more.
   */
  @Override
  public RequestTypeKey reduceKey( ) {
    // Key contains http method
    String lReducedURI;
    if (httpMethod != null) {
      lReducedURI = requestURI;
    }
    // Check if URI can be further reduced.
    else {
      int lLastIndex = key.lastIndexOf('/');
      if (lLastIndex > 0) {
        lReducedURI = key.substring(0, lLastIndex);
      }
      else {
        lReducedURI = null;
      }
    }

    // Create new reduced request type key.
    RequestTypeKey lReducedKey;
    if (lReducedURI != null) {
      lReducedKey = new RESTRequestTypeKey(lReducedURI, null);
    }
    // Further reducing of the key is not possible.
    else {
      lReducedKey = null;
    }
    return lReducedKey;
  }

  /**
   * Method returns hash code according to the definitions of {@link Object#hashCode()}
   */
  @Override
  public int hashCode( ) {
    return key.hashCode();
  }

  /**
   * Method implements equals according to definitions of {@link Object#equals(Object)}
   */
  @Override
  public boolean equals( Object pRequestKey ) {
    boolean lEqual;

    // Same instance
    if (this == pRequestKey) {
      lEqual = true;
    }
    // Passed key is not null
    else if (pRequestKey != null) {
      if (pRequestKey instanceof RESTRequestTypeKey) {
        lEqual = key.equals(((RESTRequestTypeKey) pRequestKey).key);
      }
      else {
        lEqual = false;
      }
    }
    // Passed key is null.
    else {
      lEqual = false;
    }
    return lEqual;
  }

  /**
   * Method returns a string representation of this object.
   * 
   * @return String representation of this object. The method never returns null.
   */
  @Override
  public String toString( ) {
    return key;
  }
}
