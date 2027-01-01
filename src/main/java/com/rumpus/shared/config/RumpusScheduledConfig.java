package com.rumpus.shared.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import com.rumpus.common.Config.Scheduled.ScheduledConfig;
import com.rumpus.common.Scheduled.ScheduledJobInitializer;
import com.rumpus.common.Scheduled.ScheduledJobScheduler;
import com.rumpus.common.Scheduled.JobHandler.ScheduledJobExecutionCleanupHandler;
import com.rumpus.common.Scheduled.JobHandler.TestScheduledJobHandler;
import com.rumpus.common.Scheduled.JobHandler.LongRunningTestScheduledJobHandler;

/**
 * Rumpus application configuration for scheduled jobs.
 *
 * Imports the shared scheduled-job infrastructure and registers
 * application-specific scheduled job handlers.
 */
@Configuration
@Import({
        // Shared scheduled job infrastructure
        ScheduledConfig.class,

        // Scheduled job components
        ScheduledJobScheduler.class,
        ScheduledJobInitializer.class,

        // Rumpus scheduled job handlers
        TestScheduledJobHandler.class,
        ScheduledJobExecutionCleanupHandler.class,
        LongRunningTestScheduledJobHandler.class
})
public class RumpusScheduledConfig {
}
