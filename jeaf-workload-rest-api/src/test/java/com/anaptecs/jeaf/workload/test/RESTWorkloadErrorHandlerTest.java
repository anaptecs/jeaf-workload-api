/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.Collection;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import javax.ws.rs.container.AsyncResponse;
import javax.ws.rs.container.TimeoutHandler;
import javax.ws.rs.core.Response;

import com.anaptecs.jeaf.workload.api.rest.RESTRequestTypeKey;
import com.anaptecs.jeaf.workload.api.rest.RESTWorkloadErrorHandler;
import com.anaptecs.jeaf.xfun.api.checks.Assert;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RESTWorkloadErrorHandlerTest {
  @Test
  @Order(10)
  public void testRequestRejected( ) {
    TestAsyncResponse lAsyncResponse = new TestAsyncResponse();
    RESTWorkloadErrorHandler lErrorHandler = new RESTWorkloadErrorHandler(lAsyncResponse);

    RuntimeException lException = new RuntimeException("Queue already full.");
    lErrorHandler.requestRejected(new RESTRequestTypeKey("api/v2/excute", "PUT"), lException);
    assertNotNull(lAsyncResponse.response);
    assertNull(lAsyncResponse.throwable);
    Response lResponse = (Response) lAsyncResponse.response;
    assertEquals(Response.Status.SERVICE_UNAVAILABLE, lResponse.getStatusInfo());
    assertEquals("Request rejected due to maximum load limitations. Queue already full.",
        lResponse.getEntity().toString().trim());
  }

  @Test
  @Order(20)
  public void testMaximumLatencyExceeded( ) {
    TestAsyncResponse lAsyncResponse = new TestAsyncResponse();
    RESTWorkloadErrorHandler lErrorHandler = new RESTWorkloadErrorHandler(lAsyncResponse);

    RuntimeException lException = new RuntimeException("Maximum latency exeeded.");
    lErrorHandler.maximumLatencyExceeded(new RESTRequestTypeKey("api/v2/do", "POST"), lException);
    assertNotNull(lAsyncResponse.response);
    assertNull(lAsyncResponse.throwable);
    Response lResponse = (Response) lAsyncResponse.response;
    assertEquals(Response.Status.SERVICE_UNAVAILABLE, lResponse.getStatusInfo());
    assertEquals(lException.getMessage(), lResponse.getEntity());
  }

  @Test
  @Order(30)
  public void testErrorHandlerCreation( ) {
    // Good cases are already covered by tests before.

    try {
      new RESTWorkloadErrorHandler(null);
      fail("Exception expected.");
    }
    catch (IllegalArgumentException e) {
      assertEquals("Check failed. pAsyncResponse must not be NULL.", e.getMessage());
    }
  }
}

class TestAsyncResponse implements AsyncResponse {
  Object response;

  Throwable throwable;

  @Override
  public boolean resume(Object pResponse) {
    response = pResponse;
    return false;
  }

  @Override
  public boolean resume(Throwable pResponse) {
    throwable = pResponse;
    return false;
  }

  @Override
  public boolean cancel( ) {
    Assert.internalError("Not supporred.");
    return false;
  }

  @Override
  public boolean cancel(int pRetryAfter) {
    Assert.internalError("Not supporred.");
    return false;
  }

  @Override
  public boolean cancel(Date pRetryAfter) {
    Assert.internalError("Not supporred.");
    return false;
  }

  @Override
  public boolean isSuspended( ) {
    Assert.internalError("Not supporred.");
    return false;
  }

  @Override
  public boolean isCancelled( ) {
    Assert.internalError("Not supporred.");
    return false;
  }

  @Override
  public boolean isDone( ) {
    Assert.internalError("Not supporred.");
    return false;
  }

  @Override
  public boolean setTimeout(long pTime, TimeUnit pUnit) {
    Assert.internalError("Not supporred.");
    return false;
  }

  @Override
  public void setTimeoutHandler(TimeoutHandler pHandler) {
    Assert.internalError("Not supporred.");
  }

  @Override
  public Collection<Class<?>> register(Class<?> pCallback) {
    Assert.internalError("Not supporred.");
    return null;
  }

  @Override
  public Map<Class<?>, Collection<Class<?>>> register(Class<?> pCallback, Class<?>... pCallbacks) {
    Assert.internalError("Not supporred.");
    return null;
  }

  @Override
  public Collection<Class<?>> register(Object pCallback) {
    Assert.internalError("Not supporred.");
    return null;
  }

  @Override
  public Map<Class<?>, Collection<Class<?>>> register(Object pCallback, Object... pCallbacks) {
    Assert.internalError("Not supporred.");
    return null;
  }
}
