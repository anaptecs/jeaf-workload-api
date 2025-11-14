/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.concurrent.TimeUnit;

import com.anaptecs.jeaf.workload.annotations.ElasticWorkloadConfig;
import com.anaptecs.jeaf.workload.annotations.EndpointsGroup;
import com.anaptecs.jeaf.workload.annotations.HTTPMethod;
import com.anaptecs.jeaf.workload.annotations.PipelineConfig;
import com.anaptecs.jeaf.workload.annotations.QueueType;
import com.anaptecs.jeaf.workload.annotations.RequestPriority;
import com.anaptecs.jeaf.workload.annotations.Resource;
import com.anaptecs.jeaf.workload.annotations.StaticWorkloadConfig;
import com.anaptecs.jeaf.workload.annotations.WorkloadMapping;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class WorkloadAnnotationsTest {
  @Test
  @Order(10)
  public void testPipelineAnnotation( ) {
    PipelineConfig lPipelineAnnotation = MinimalPipeline.class.getAnnotation(PipelineConfig.class);

    // Check max thread size
    assertEquals(-1, lPipelineAnnotation.maxThreads());

    // Check default values
    assertEquals("", lPipelineAnnotation.name());
    assertEquals("", lPipelineAnnotation.description());
    assertEquals(2, lPipelineAnnotation.coreThreads());
    assertEquals(Thread.NORM_PRIORITY, lPipelineAnnotation.threadPriority());
    assertEquals(60000, lPipelineAnnotation.maxThreadKeepAlive());
    assertEquals(QueueType.FIFO, lPipelineAnnotation.queueType());
    assertEquals(50, lPipelineAnnotation.maxQueueDepth());
    assertEquals(-1, lPipelineAnnotation.maxLatency());
    assertEquals(TimeUnit.MILLISECONDS, lPipelineAnnotation.timeUnit());
    assertEquals(false, lPipelineAnnotation.defaultPipeline());

    lPipelineAnnotation = DefaultPipeline.class.getAnnotation(PipelineConfig.class);

    // Check default values
    assertEquals("DefaultPipeline", lPipelineAnnotation.name());
    assertEquals("Default pipeline for all kinds of request that do not have a special pipeline configured",
        lPipelineAnnotation.description());
    assertEquals(1, lPipelineAnnotation.coreThreads());
    assertEquals(2, lPipelineAnnotation.maxThreads());
    assertEquals(5, lPipelineAnnotation.threadPriority());
    assertEquals(60000, lPipelineAnnotation.maxThreadKeepAlive());
    assertEquals(QueueType.PRIORIZED, lPipelineAnnotation.queueType());
    assertEquals(50, lPipelineAnnotation.maxQueueDepth());
    assertEquals(200, lPipelineAnnotation.maxLatency());
    assertEquals(TimeUnit.MILLISECONDS, lPipelineAnnotation.timeUnit());
    assertEquals(true, lPipelineAnnotation.defaultPipeline());
  }

  @Test
  @Order(20)
  public void testElasticWorkloadAnnotation( ) {
    ElasticWorkloadConfig lAnnotation = ElasticWorkloadConfiguration.class.getAnnotation(ElasticWorkloadConfig.class);
    WorkloadMapping lWorkloadMapping = lAnnotation.workloadMapping();
    assertNotNull(lWorkloadMapping);

    assertEquals(ElasticPipeline.class, lWorkloadMapping.pipeline());
    assertEquals(RequestPriority.MEDIUM, lWorkloadMapping.requestPriority());
    EndpointsGroup lEndpoints = lWorkloadMapping.endpoints();
    assertNotNull(lEndpoints);
    Resource[] lResources = lEndpoints.resources();
    assertEquals(1, lResources.length);
    Resource lResource = lResources[0];
    assertEquals("api/execute", lResource.path());
    assertEquals(2, lResource.httpMethods().length);
    assertEquals(HTTPMethod.GET, lResource.httpMethods()[0]);
    assertEquals(HTTPMethod.POST, lResource.httpMethods()[1]);

    String[] lEndpointURLs = lEndpoints.endpointURLs();
    assertEquals(2, lEndpointURLs.length);
    assertEquals("api/abc", lEndpointURLs[0]);
    assertEquals("api/xyz", lEndpointURLs[1]);
  }

  @Test
  @Order(30)
  public void testStaticWorkloadAnnotation( ) {
    StaticWorkloadConfig lAnnotation =
        MinimalStaticWorkloadConfiguration.class.getAnnotation(StaticWorkloadConfig.class);

    // Test default values.
    assertEquals(-1, lAnnotation.maxExecutionTime());
    assertEquals(-1, lAnnotation.maxLatency());
    assertEquals(-1, lAnnotation.maxLatencyPercent());
    assertEquals(TimeUnit.MILLISECONDS, lAnnotation.timeUnit());

    WorkloadMapping lWorkloadMapping = lAnnotation.workloadMapping();
    assertNotNull(lWorkloadMapping);

    assertEquals(StaticPipeline.class, lWorkloadMapping.pipeline());
    assertEquals(RequestPriority.LOW, lWorkloadMapping.requestPriority());
    EndpointsGroup lEndpoints = lWorkloadMapping.endpoints();
    assertNotNull(lEndpoints);
    Resource[] lResources = lEndpoints.resources();
    assertEquals(0, lResources.length);

    String[] lEndpointURLs = lEndpoints.endpointURLs();
    assertEquals(1, lEndpointURLs.length);
    assertEquals("api/static", lEndpointURLs[0]);

    lAnnotation = StaticWorkloadConfiguration.class.getAnnotation(StaticWorkloadConfig.class);
    assertEquals(100, lAnnotation.maxExecutionTime());
    assertEquals(20, lAnnotation.maxLatency());
    assertEquals(33, lAnnotation.maxLatencyPercent());
    assertEquals(TimeUnit.MILLISECONDS, lAnnotation.timeUnit());
  }
}
