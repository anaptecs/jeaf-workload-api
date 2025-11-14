package com.anaptecs.jeaf.workload.api;

import com.anaptecs.jeaf.xfun.annotations.MessageResource;
import com.anaptecs.jeaf.xfun.api.XFun;
import com.anaptecs.jeaf.xfun.api.errorhandling.ErrorCode;
import com.anaptecs.jeaf.xfun.api.messages.MessageID;
import com.anaptecs.jeaf.xfun.api.messages.MessageRepository;

/**
 * Class contains all generated message constants for JEAF Workload Management.
 *
 * @author JEAF Development Team
 * @version 1.0
 */
@MessageResource(path = "WorkloadMessages.xml")
public final class WorkloadMessages {
  /**
   * Constant for XML file that contains all messages that are defined within this class.
   */
  private static final String MESSAGE_RESOURCE = "WorkloadMessages.xml";

  /**
   * Exceptions with this error code are thrown if JEAF's Workload Management is not able to resolve a pipeline for a
   * request.
   */
  public static final ErrorCode NO_PIPELINE_FOUND;

  /**
   * Message is used in traces when a queued request will be really executed.
   */
  public static final MessageID EXECUTING_REQUEST;

  /**
   * Exceptions with this error code are thrown if JEAF's Workload Management determines that a request was longer
   * queued than the configured maximum latency.
   */
  public static final ErrorCode REJECTING_REQUEST_DUE_TO_LATENCY_LIMIT;

  /**
   * Exceptions with this error code are thrown if more than one default pipeline is configured.
   */
  public static final ErrorCode MULTIPLE_DEFAULT_PIPELINES;

  /**
   * Exceptions with this error code are thrown if a pipeline is referenced that does not exist.
   */
  public static final ErrorCode NOT_EXISTING_PIPELINE_CONFIGURED;

  /**
   * Exceptions with this error code are thrown if no pipelines were configured.
   */
  public static final ErrorCode NO_PIPELINES_CONFIGURED;

  /**
   * Exceptions with this error code are thrown if no workload mappings were configured.
   */
  public static final ErrorCode NO_WORKLOAD_MAPPINGS_AVAILABLE;

  /**
   * Exceptions with this error code are thrown if an error occurs during loading of pipeline configuration from YAML
   * file.
   */
  public static final ErrorCode UNABLE_TO_LOAD_YAML_CONFIG;

  /**
   * Execption with this error code are thrown in case that an XpathException occurs when trying to evaluate the request
   * type of a SOAP call.
   */
  public static final ErrorCode XPATH_EXCEPTION_WHEN_EVALUATIONG_REQUEST_TYPE;

  /**
   * Exceptions with this error code are thrown in case that a request is configured to be a soap request but does not
   * use http method ''POST''.
   */
  public static final ErrorCode INVALID_METHOD_FOR_SOAP_REQUEST;

  /**
   * Exceptions with this error code are thrown in case that no proxy configuration is available for a request URI.
   */
  public static final ErrorCode NO_PROXY_CONFIGURATION;

  /**
   * Exceptions with this error code are thrown in case that the proxy configuration could not read loaded.
   */
  public static final ErrorCode UNABLE_TO_LOAD_PROXY_CONFIGURATION;

  /**
   * Exceptions with this error code are thrown in case that the used YAML configuration file has some error.
   */
  public static final ErrorCode INVALID_WORKLOAD_PROXY_CONFIGURATION_FILE;

  /**
   * Exceptions with this error code are thrown in case that a SOAP request has an empty body.
   */
  public static final ErrorCode SOAP_REQUEST_HAS_EMPTY_BODY;

  /**
   * Exceptions with this error code are thrown in case that an IOException occurs when trying to read the request body.
   */
  public static final ErrorCode IOEXCEPTION_WHEN_READING_REQUEST_BODY;

  /**
   * Exceptions with this error code will be thrown in case that a caller tries to delegate a request where a problem
   * was recognized during analysis.
   */
  public static final ErrorCode UNABLE_TO_DELEGATE_REQUEST;

  /**
   * Exceptions with this error code are thrown in case that it is tried to send the same request twice.
   */
  public static final ErrorCode REQUEST_CAN_ONLY_BE_SENT_ONCE;

  /**
   * Exceptions with this error code are thrown in case that a proxy server is not available.
   */
  public static final ErrorCode SERIVCE_UNAVAILABLE;

  /**
   * Exceptions with this error code are thrown in case that a proxy server is not available as the circuit breaker is
   * open
   */
  public static final ErrorCode CIRCUIT_BREAKER_OPEN;

  /**
   * Execptions with this error code are thrown in case that the workload proxy server is started without passing the
   * name of the configuration file.
   */
  public static final ErrorCode NO_WORKLOAD_PROXY_CONFIG_FILE;

  /**
   * Exceptions with this error code are thrown in case that it is not possible to load a workload proxy or pipeline
   * configuration file
   */
  public static final ErrorCode UNABLE_TO_LOAD_CONFIG_FILE;

  /**
   * Exceptions with this error code are thrown if the passed configuration file does not exist.
   */
  public static final ErrorCode WORKLOAD_PROXY_FILE_DOES_NOT_EXIST;

  /**
   * Exceptions with this error code are thrown in case that the workload proxy configuration file does not have an
   * entry for the pipeline configuration.
   */
  public static final ErrorCode PIPELINE_CONFIG_ENTRY_MISSING;

  /**
   * Exceptions with this error code are thrown if the pipeline configuration file does not exist.
   */
  public static final ErrorCode PIPELINE_CONFIG_FILE_DOES_NOT_EXIST;

  /**
   * Exceptions with this error code are thrown in case that the URL of the proxy target server is invalid.
   */
  public static final ErrorCode INVALID_TARGET_PROXY_URL;

  /**
   * This error code will be used in case that the maximum load is reached.
   */
  public static final ErrorCode MAX_LOAD_LIMIT_REACHED;

  /**
   * This error code will be used in case that the maximum load is reached.
   */
  public static final ErrorCode MAX_LOAD_LIMIT_REACHED_HTTP_RESPONSE;

  /**
   * This error code will be used in case that the maximum wait latency for a request is exceeded. In other words the
   * request was queued longer that it is supposed to be..
   */
  public static final ErrorCode MAX_WAIT_LATENCY_EXCEEDED;

  /**
   * This error code is used in case that already in the upstream servlet filter an overload is detected.
   */
  public static final ErrorCode PIPELINE_OVERLOADED;
  /**
   * Static initializer contains initialization for all generated constants.
   */
  static {
    MessageRepository lRepository = XFun.getMessageRepository();
    lRepository.loadResource(MESSAGE_RESOURCE);
    // Handle all info messages.
    EXECUTING_REQUEST = lRepository.getMessageID(8001);
    // Handle all messages for errors.
    NO_PIPELINE_FOUND = lRepository.getErrorCode(8000);
    REJECTING_REQUEST_DUE_TO_LATENCY_LIMIT = lRepository.getErrorCode(8002);
    MULTIPLE_DEFAULT_PIPELINES = lRepository.getErrorCode(8003);
    NOT_EXISTING_PIPELINE_CONFIGURED = lRepository.getErrorCode(8004);
    NO_PIPELINES_CONFIGURED = lRepository.getErrorCode(8005);
    NO_WORKLOAD_MAPPINGS_AVAILABLE = lRepository.getErrorCode(8006);
    UNABLE_TO_LOAD_YAML_CONFIG = lRepository.getErrorCode(8007);
    XPATH_EXCEPTION_WHEN_EVALUATIONG_REQUEST_TYPE = lRepository.getErrorCode(8008);
    INVALID_METHOD_FOR_SOAP_REQUEST = lRepository.getErrorCode(8009);
    NO_PROXY_CONFIGURATION = lRepository.getErrorCode(8010);
    UNABLE_TO_LOAD_PROXY_CONFIGURATION = lRepository.getErrorCode(8011);
    INVALID_WORKLOAD_PROXY_CONFIGURATION_FILE = lRepository.getErrorCode(8012);
    SOAP_REQUEST_HAS_EMPTY_BODY = lRepository.getErrorCode(8013);
    IOEXCEPTION_WHEN_READING_REQUEST_BODY = lRepository.getErrorCode(8014);
    UNABLE_TO_DELEGATE_REQUEST = lRepository.getErrorCode(8015);
    REQUEST_CAN_ONLY_BE_SENT_ONCE = lRepository.getErrorCode(8016);
    SERIVCE_UNAVAILABLE = lRepository.getErrorCode(8017);
    CIRCUIT_BREAKER_OPEN = lRepository.getErrorCode(8018);
    NO_WORKLOAD_PROXY_CONFIG_FILE = lRepository.getErrorCode(8019);
    UNABLE_TO_LOAD_CONFIG_FILE = lRepository.getErrorCode(8020);
    WORKLOAD_PROXY_FILE_DOES_NOT_EXIST = lRepository.getErrorCode(8021);
    PIPELINE_CONFIG_ENTRY_MISSING = lRepository.getErrorCode(8022);
    PIPELINE_CONFIG_FILE_DOES_NOT_EXIST = lRepository.getErrorCode(8023);
    INVALID_TARGET_PROXY_URL = lRepository.getErrorCode(8024);
    MAX_LOAD_LIMIT_REACHED = lRepository.getErrorCode(8025);
    MAX_LOAD_LIMIT_REACHED_HTTP_RESPONSE = lRepository.getErrorCode(8026);
    MAX_WAIT_LATENCY_EXCEEDED = lRepository.getErrorCode(8027);
    PIPELINE_OVERLOADED = lRepository.getErrorCode(8028);
    // Handle all localized strings.
  }

  /**
   * Constructor is private to ensure that no instances of this class will be created.
   */
  private WorkloadMessages( ) {
    // Nothing to do.
  }
}