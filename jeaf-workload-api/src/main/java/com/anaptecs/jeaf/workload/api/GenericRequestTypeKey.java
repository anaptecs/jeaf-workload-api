/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.api;

import com.anaptecs.jeaf.xfun.api.checks.Check;

/**
 * Class implements a generic request type key.
 * 
 * @author JEAF Development Team
 */
public class GenericRequestTypeKey implements RequestTypeKey {
  /**
   * The key ;-)
   */
  private final String key;

  /**
   * Initialize object.
   * 
   * @param pKey String that should be used as request type key. The parameter must not be null.
   */
  public GenericRequestTypeKey( String pKey ) {
    Check.checkInvalidParameterNull(pKey, "pKey");
    key = pKey;
  }

  /**
   * {@link RequestTypeKey#getKey()}
   */
  @Override
  public String getKey( ) {
    return key;
  }

  /**
   * For a generic key reducing it is not supported.
   * 
   * {@link RequestTypeKey#reduceKey()}
   */
  @Override
  public RequestTypeKey reduceKey( ) {
    // In case of a generic key reducing is not possible / supported.
    return null;
  }

  /**
   * {@link Object#hashCode()}
   */
  @Override
  public int hashCode( ) {
    return key.hashCode();
  }

  /**
   * {@link Object#equals(Object)}
   */
  @Override
  public boolean equals( Object pOtherObject ) {
    boolean lEqual;
    if (pOtherObject != null) {
      GenericRequestTypeKey lOtherKey = (GenericRequestTypeKey) pOtherObject;
      lEqual = key.equals(lOtherKey.key);
    }
    else {
      lEqual = false;
    }
    return lEqual;
  }

}
