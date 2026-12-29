package com.rumpus.shared.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import com.rumpus.common.Config.Server.ServerPortConfig;
import com.rumpus.common.Config.EventLog.EventLogConfig;
import com.rumpus.common.Config.Integration.GitHub.GitHubConfig;
import com.rumpus.common.Config.IssueTracker.IssueTrackerConfig;
import com.rumpus.common.Config.Scheduled.ScheduledConfig;
import com.rumpus.common.Config.Scheduled.StringToStatusConverter;
import com.rumpus.common.Config.Server.ServerConfig;
import com.rumpus.common.Config.Session.CommonJdbcHttpSessionConfig;
import com.rumpus.common.Config.Time.TimeConfig;
import com.rumpus.common.Config.User.AuthRolesConfig;
import com.rumpus.common.Security.Authentication.AuthenticationChecker;
import com.rumpus.common.Exception.GlobalApiExceptionHandler;
import com.rumpus.common.Scheduled.ScheduledJobInitializer;
import com.rumpus.common.Scheduled.ScheduledJobRegistry;
import com.rumpus.common.Scheduled.ScheduledJobScheduler;
import com.rumpus.common.Scheduled.Job.TestScheduledJobHandler;

@Configuration
@Import({
        CommonJdbcHttpSessionConfig.class,
        ServerConfig.class,
        ServerPortConfig.class,
        AuthRolesConfig.class,
        TimeConfig.class,
        GitHubConfig.class,
        IssueTrackerConfig.class,
        EventLogConfig.class,
        GlobalApiExceptionHandler.class,

        // Scheduled
        ScheduledConfig.class,
        StringToStatusConverter.class,
        ScheduledJobInitializer.class,
        ScheduledJobRegistry.class,
        ScheduledJobScheduler.class,
        TestScheduledJobHandler.class
})
public class SharedConfig {

    @Bean
    public AuthenticationChecker authChecker() {
        return new AuthenticationChecker();
    }
}
