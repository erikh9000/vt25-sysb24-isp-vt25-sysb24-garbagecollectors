package org.ics.interceptors;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.InvocationContext;

public class ClassInterceptor {
	//Logging method:
	@AroundInvoke
	public Object logMethod(InvocationContext context) throws Exception {
		//Print Class, Method and Parameters:
		System.out.println("------------------INTERCEPTOR---------------------");
		System.out.println("Class: " + context.getTarget().getClass().getName());
		System.out.println("Method: " + context.getMethod().getName());
		System.out.println("Parameters (" + context.getParameters().length + "):");
		for (Object param : context.getParameters()) {
			System.out.println("  " + param);
		}
		
		//Divider for readability:
		System.out.println("--------------------------------------------------");
		
		//Proceed with the method invocation:
		return context.proceed();
	}
}
