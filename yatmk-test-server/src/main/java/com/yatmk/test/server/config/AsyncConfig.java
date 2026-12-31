package com.yatmk.test.server.config;


import java.util.Map;
import java.util.concurrent.Executor;
import org.slf4j.MDC;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskDecorator;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;


@Configuration
public class AsyncConfig {

	@Bean( name = "asyncExecutor" )
	public Executor getAsyncExecutor() {
		ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
		executor.setCorePoolSize(5);
		executor.setMaxPoolSize(10);
		executor.setQueueCapacity(100);
		executor.setThreadNamePrefix("test-async-");
		executor.setTaskDecorator(mdcTaskDecorator());
		executor.initialize();
		return executor;
	}

	private TaskDecorator mdcTaskDecorator() {
		return runnable -> {
			Map<String, String> contextMap = MDC.getCopyOfContextMap();
			return () -> {
				Map<String, String> previous = MDC.getCopyOfContextMap();
				try {
					if ( contextMap != null ) {
						MDC.setContextMap(contextMap);
					} else {
						MDC.clear();
					}
					runnable.run();
				} finally {
					if ( previous != null ) {
						MDC.setContextMap(previous);
					} else {
						MDC.clear();
					}
				}
			};
		};
	}

}
