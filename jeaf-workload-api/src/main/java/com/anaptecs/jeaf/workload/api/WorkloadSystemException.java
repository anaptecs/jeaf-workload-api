/**
 * Copyright 2004 - 2020 anaptecs GmbH, Burgstr. 96, 72764 Reutlingen, Germany
 *
 * All rights reserved.
 */
package com.anaptecs.jeaf.workload.api;

import com.anaptecs.jeaf.xfun.api.errorhandling.ErrorCode;
import com.anaptecs.jeaf.xfun.api.errorhandling.JEAFSystemException;

public class WorkloadSystemException extends JEAFSystemException {
  private static final long serialVersionUID = 1L;

  public WorkloadSystemException( ErrorCode pErrorCode ) {
    super(pErrorCode);
  }

  public WorkloadSystemException( ErrorCode pErrorCode, String... pMessageParameters ) {
    super(pErrorCode, pMessageParameters);
  }

  public WorkloadSystemException( ErrorCode pErrorCode, Throwable pCause, String... pMessageParameters ) {
    super(pErrorCode, pCause, pMessageParameters);
  }

  public WorkloadSystemException( ErrorCode pErrorCode, Throwable pCause ) {
    super(pErrorCode, pCause);
  }
}
