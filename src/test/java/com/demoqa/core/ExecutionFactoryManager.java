package com.demoqa.core;

import com.demoqa.enums.ExecutionType;
import com.demoqa.execution.CloudExecutionStrategy;
import com.demoqa.execution.ExecutionStrategy;
import com.demoqa.execution.GridExecutionStrategy;
import com.demoqa.execution.LocalExecutionStrategy;


public class ExecutionFactoryManager {
	
	public static ExecutionStrategy executionStrategy;
	
	public static ExecutionStrategy getExecutionStrategy(ExecutionType execution) {
		
		switch (execution) {
		case LOCAL			:	executionStrategy = new LocalExecutionStrategy()  	; break;
		case DOCKER_GRID	: 	executionStrategy = new GridExecutionStrategy()		; break;
		case BROWSERSTACK	: 	executionStrategy = new CloudExecutionStrategy()	; break;

		default: System.out.println("Execution selection Type is Incorrect.. ");
		}
		return executionStrategy;
	}
}
