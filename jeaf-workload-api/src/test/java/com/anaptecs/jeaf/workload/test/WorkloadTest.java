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
import static org.junit.jupiter.api.Assertions.fail;

import com.anaptecs.jeaf.workload.api.GenericRequestType;
import com.anaptecs.jeaf.workload.api.GenericRequestTypeKey;
import com.anaptecs.jeaf.workload.api.Workload;
import com.anaptecs.jeaf.workload.api.WorkloadConfiguration;
import com.anaptecs.jeaf.workload.api.WorkloadManager;
import com.anaptecs.jeaf.workload.api.WorkloadMessages;
import com.anaptecs.jeaf.workload.api.WorkloadSystemException;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class WorkloadTest {
  @Test
  @Order(10)
  public void testWorkloadConfiguration( ) {
    // Test good cases
    WorkloadConfiguration lWorkloadConfiguration = new WorkloadConfiguration("TEST_WORKLOAD_MANAGER", "TEST", true);
    WorkloadManager lWorkloadManager = lWorkloadConfiguration.getWorkloadManager();
    assertNotNull(lWorkloadManager);
    assertEquals(TestWorkloadManagerImpl.class, lWorkloadManager.getClass());

    // Test error handling.
    try {
      new WorkloadConfiguration("TEST_WORKLOAD_MANAGER", "NotExistingFile", true);
      fail("Exception expected.");
    }
    catch (RuntimeException e) {
      assertEquals(
          "Configuration error. Default configuration class 'com.anaptecs.jeaf.workload.impl.DefaultWorkloadConfiguration' is not in classpath AND no custom configuration could be loaded from resource file 'NotExistingFile/TEST_WORKLOAD_MANAGER'. Please check your custom configuration file and your classpath.",
          e.getMessage());
    }
  }

  @Test
  @Order(20)
  public void testWorkloadAccess( ) {
    WorkloadManager lWorkloadManager = Workload.getWorkloadManager();
    assertNotNull(lWorkloadManager);
    assertEquals(TestWorkloadManagerImpl.class, lWorkloadManager.getClass());
  }

  @Test
  @Order(20)
  public void testWorkloadSystemException( ) {
    // Error code only.
    WorkloadSystemException lException =
        new WorkloadSystemException(WorkloadMessages.REJECTING_REQUEST_DUE_TO_LATENCY_LIMIT);
    assertEquals(WorkloadMessages.REJECTING_REQUEST_DUE_TO_LATENCY_LIMIT, lException.getErrorCode());
    assertNull(lException.getMessageParameters());

    try {
      new WorkloadSystemException(null);
      fail();
    }
    catch (IllegalArgumentException e) {
      assertEquals("'pErrorCode' must not be null.", e.getMessage());
    }

    // Error code and params
    lException = new WorkloadSystemException(WorkloadMessages.MULTIPLE_DEFAULT_PIPELINES, "a", "b");
    assertEquals(WorkloadMessages.MULTIPLE_DEFAULT_PIPELINES, lException.getErrorCode());
    assertEquals(2, lException.getMessageParameters().length);
    assertEquals("a", lException.getMessageParameters()[0]);
    assertEquals("b", lException.getMessageParameters()[1]);

    lException = new WorkloadSystemException(WorkloadMessages.MULTIPLE_DEFAULT_PIPELINES, (String) null);
    assertEquals(WorkloadMessages.MULTIPLE_DEFAULT_PIPELINES, lException.getErrorCode());
    assertEquals(1, lException.getMessageParameters().length);
    assertNull(lException.getMessageParameters()[0]);

    // Exception with cause
    RuntimeException lCause = new RuntimeException("No message");
    lException = new WorkloadSystemException(WorkloadMessages.NOT_EXISTING_PIPELINE_CONFIGURED, lCause);
    assertEquals(WorkloadMessages.NOT_EXISTING_PIPELINE_CONFIGURED, lException.getErrorCode());
    assertEquals(0, lException.getMessageParameters().length);
    assertEquals(lCause, lException.getCause());

    // Full blown exception
    lException = new WorkloadSystemException(WorkloadMessages.MULTIPLE_DEFAULT_PIPELINES, lCause, "a", "b", "c");
    assertEquals(WorkloadMessages.MULTIPLE_DEFAULT_PIPELINES, lException.getErrorCode());
    assertEquals(3, lException.getMessageParameters().length);
    assertEquals("a", lException.getMessageParameters()[0]);
    assertEquals("b", lException.getMessageParameters()[1]);
    assertEquals("c", lException.getMessageParameters()[2]);
    assertEquals(lCause, lException.getCause());
  }

  @Test
  @Order(30)
  public void testGenericRequestType( ) {
    // Completely test class GenericRequestTypeKey
    GenericRequestTypeKey lKey1 = new GenericRequestTypeKey("I'm just a key");
    assertEquals("I'm just a key", lKey1.getKey());
    GenericRequestTypeKey lKey2 = new GenericRequestTypeKey("KEY_2");
    assertEquals("KEY_2", lKey2.getKey());
    assertFalse(lKey1.equals(lKey2));
    GenericRequestTypeKey lSameKey = new GenericRequestTypeKey("KEY_2");
    assertEquals(lKey2, lSameKey);
    assertEquals(lKey2.hashCode(), lSameKey.hashCode());
    assertNull(lKey1.reduceKey());
    assertFalse(lKey1.equals(null));

    // Test exception handling
    try {
      new GenericRequestTypeKey(null);
    }
    catch (IllegalArgumentException e) {
      assertEquals("Check failed. pKey must not be NULL.", e.getMessage());
    }

    // Test class GenericRequestType
    GenericRequestType lRequestType = new GenericRequestType("Another simple key");
    assertEquals("Another simple key", lRequestType.getRequestKey().getKey());
  }

}
