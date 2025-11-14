/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.HashMap;
import java.util.Map;

import com.anaptecs.jeaf.workload.api.RequestTypeKey;
import com.anaptecs.jeaf.workload.api.rest.RESTRequestType;
import com.anaptecs.jeaf.workload.api.rest.RESTRequestTypeKey;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RESTRequestTypeTest {
  @SuppressWarnings("unlikely-arg-type")
  @Test
  @Order(10)
  public void testRESTRequestTypeKey( ) {
    RESTRequestTypeKey lKey = new RESTRequestTypeKey("api/v1/resource", "GET");
    assertEquals("api/v1/resource (GET)", lKey.getKey());

    RESTRequestTypeKey lOtherKey = new RESTRequestTypeKey("api/v2/resource", null);
    assertEquals("api/v2/resource", lOtherKey.getKey());

    // Test error cases.
    try {
      new RESTRequestTypeKey(null, "");
      fail("Exception expected.");
    }
    catch (IllegalArgumentException e) {
      assertEquals("Check failed. pRequestURI must not be NULL.", e.getMessage());
    }

    // Test reducing key.
    RequestTypeKey lReducedKey = lKey.reduceKey();
    assertEquals("api/v1/resource", lReducedKey.getKey());
    lReducedKey = lReducedKey.reduceKey();
    assertEquals("api/v1", lReducedKey.getKey());
    lReducedKey = lReducedKey.reduceKey();
    assertEquals("api", lReducedKey.getKey());
    lReducedKey = lReducedKey.reduceKey();
    assertNull(lReducedKey);

    // Test equals(...) and hashCode(...)
    RESTRequestTypeKey lSameKey = new RESTRequestTypeKey("api/v1/resource", "GET");

    assertEquals(lKey.hashCode(), lSameKey.hashCode());
    assertFalse(lKey.hashCode() == lOtherKey.hashCode());

    assertTrue(lKey.equals(lSameKey));
    assertTrue(lKey.equals(lKey));
    assertFalse(lKey.equals(lOtherKey));
    assertFalse(lKey.equals(lKey.reduceKey()));
    assertFalse(lKey.equals(null));

    // Test usage in map
    Map<RequestTypeKey, String> lMap = new HashMap<>();
    lMap.put(lKey, "lKey");
    lMap.put(lReducedKey, "lReducedKey");
    lMap.put(lOtherKey, "lOtherKey");

    assertEquals("lKey", lMap.get(lKey));
    assertEquals("lReducedKey", lMap.get(lReducedKey));
    assertEquals("lOtherKey", lMap.get(lOtherKey));

    lMap.put(lSameKey, "lSameKey");
    assertEquals("lSameKey", lMap.get(lKey));
    assertEquals("lSameKey", lMap.get(lSameKey));

    // Test toString
    assertEquals(lKey.getKey(), lKey.toString());

    // Test with anonymous class is required for full test coverage
    assertFalse(lKey.equals(new RequestTypeKey() {
      @Override
      public RequestTypeKey reduceKey( ) {
        return null;
      }

      @Override
      public String getKey( ) {
        return null;
      }
    }));
  }

  @Test
  @Order(20)
  public void testRESTRequestType( ) {
    // Test object creation
    RESTRequestType lRequestType = new RESTRequestType("api/v1/resource", "GET");
    assertEquals("api/v1/resource", lRequestType.getRequestURI());
    assertEquals("GET", lRequestType.getHTTPMethod());
    RequestTypeKey lRequestKey = lRequestType.getRequestKey();
    assertNotNull(lRequestKey);
    assertEquals("api/v1/resource (GET)", lRequestKey.getKey());

    // Test error cases
    try {
      new RESTRequestType(null, "POST");
      fail("Exception expected");
    }
    catch (IllegalArgumentException e) {
      assertEquals("Check failed. pRequestURI must not be NULL.", e.getMessage());
    }
    try {
      new RESTRequestType(null, null);
      fail("Exception expected");
    }
    catch (IllegalArgumentException e) {
      assertEquals("Check failed. pRequestURI must not be NULL.", e.getMessage());
    }
    try {
      new RESTRequestType("api/static", null);
      fail("Exception expected");
    }
    catch (IllegalArgumentException e) {
      assertEquals("Check failed. pHttpMethod must not be NULL.", e.getMessage());
    }

    // Test equals(...) and hashCode(...)
    RESTRequestType lSameRequestType = new RESTRequestType("api/v1/resource", "GET");
    RESTRequestType lOtherRequestType1 = new RESTRequestType("api/v2/resource", "GET");
    RESTRequestType lOtherRequestType2 = new RESTRequestType("api/v1/resource", "POST");

    assertEquals(lRequestType.hashCode(), lSameRequestType.hashCode());
    assertFalse(lRequestType.hashCode() == lOtherRequestType1.hashCode());
    assertFalse(lRequestType.hashCode() == lOtherRequestType2.hashCode());

    assertTrue(lRequestType.equals(lSameRequestType));
    assertFalse(lRequestType.equals(lOtherRequestType1));
    assertFalse(lRequestType.equals(lOtherRequestType2));
    assertFalse(lRequestType.equals(null));
  }

}
