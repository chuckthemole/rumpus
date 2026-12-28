package com.rumpus.shared.controller;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import com.rumpus.common.Controller.BugReport.BugReportController;
import com.rumpus.common.Controller.EventLogger.EventLoggerController;
import com.rumpus.common.Controller.Scheduled.ScheduledJobController;

@Configuration
@Import({
        BugReportController.class,
        EventLoggerController.class,
        ScheduledJobController.class
})
public class CommonControllerConfig {

}
