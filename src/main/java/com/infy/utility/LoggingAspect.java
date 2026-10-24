package com.infy.utility;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.aspectj.lang.annotation.AfterThrowing;

import com.infy.exception.InfyCollegeException;

public class LoggingAspect {
	private final Logger logger = LogManager.getLogger(this.getClass());
	@AfterThrowing(pointcut = "execution(* com.infy.service.*.Impl.*(..))", throwing = "exception")
	public void logServiceException(InfyCollegeException exception) {
		logger.error(exception.getMessage(), exception);
	}
}
  