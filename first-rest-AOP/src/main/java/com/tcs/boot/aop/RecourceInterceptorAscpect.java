//package com.tcs.boot.aop;
//
//import org.aspectj.lang.JoinPoint;
//import org.aspectj.lang.ProceedingJoinPoint;
//import org.aspectj.lang.annotation.After;
//import org.aspectj.lang.annotation.AfterReturning;
//import org.aspectj.lang.annotation.AfterThrowing;
//import org.aspectj.lang.annotation.Around;
//import org.aspectj.lang.annotation.Aspect;
//import org.aspectj.lang.annotation.Before;
//import org.aspectj.lang.annotation.Pointcut;
//import org.springframework.stereotype.Component;
//
//import com.tcs.boot.entity.*;
//
//import lombok.extern.slf4j.Slf4j;
//
////@Aspect
////@Component
////@Slf4j // lombok annotation for logging
//public class RecourceInterceptorAscpect {
//
//	@Pointcut("execution(  * com.tcs.boot.controller .*.*(..))")
//	public void loggingPointCut() {
//	}
//
//	@Before("loggingPointCut()") // @Before means before advice
//	public void before(JoinPoint joinPoint) {
//
////		log.info("Before method invoked :: " + joinPoint.getSignature());
//
//	}
//	
//	@Around("loggingPointCut()") public Object around(ProceedingJoinPoint
//			  joinPoint) throws Throwable {
//			  
//			  log.info("Before around method invoked :: "+ joinPoint.getSignature());
////			  log.info("Before method invoked :: "+ joinPoint.getArgs()[0]);
//			  
//			  Object object = joinPoint.proceed();
//			  
//			  if(object instanceof Loan) log.info("After method invoked.... "+
//			  joinPoint.getSignature()); 
////			  log.info("After method invoked :: "+ joinPoint.getArgs()[0]);
//			  return object;
//	}
//
//	@After("loggingPointCut()") // @After means after advice
//	public void after(JoinPoint joinPoint) {
//
////		log.info("After method invoked :: " + joinPoint.getSignature());
//
//	}
//
//}
