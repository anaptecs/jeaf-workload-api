/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.api;

/**
 * Class provides a generic mechanism to type requests that should be processed using JEAF Workload Management.
 * 
 * @author JEAF Development Team
 */
public class GenericRequestType implements RequestType {
  /**
   * Request type key of the represented request.
   */
  private final RequestTypeKey key;

  /**
   * Initialize object.
   * 
   * @param pKey Request type key that belongs to the request type. The parameter must not be null.
   */
  public GenericRequestType( String pKey ) {
    key = new GenericRequestTypeKey(pKey);
  }

  /**
   * {@link RequestType#getRequestKey()}
   */
  @Override
  public RequestTypeKey getRequestKey( ) {
    return key;
  }
}
