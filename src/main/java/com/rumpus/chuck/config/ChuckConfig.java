package com.rumpus.chuck.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.rumpus.common.ICommon;
import com.rumpus.rumpus.models.RumpusUser.RumpusUser;
import com.rumpus.rumpus.models.RumpusUser.RumpusUserFactory;
import com.rumpus.rumpus.views.RumpusAdminUserView;

/**
 * TODO: think about overriding dataSource() to use a different database for
 * different packages.
 */
@Configuration
@ComponentScan("com.rumpus.chuck")
@org.springframework.boot.context.properties.ConfigurationProperties(prefix = "rumpus")
public class ChuckConfig {

    public ChuckConfig() {
    }

    @Bean
    public RumpusAdminUserView chuckAdminUserView() {
        RumpusUserFactory userFactory = new RumpusUserFactory();
        RumpusUser user = userFactory.createUser(
                ICommon.EMPTY_UUID,
                ICommon.USERNAME,
                ICommon.EMAIL,
                ICommon.PASSWORD,
                userFactory.createMetaData());
        user.setUsername("EMPTY_USERNAME");
        user.setEncodedPassword("EMPTY_PASSWORD");
        user.setEmail("EMPTY_EMAIL");
        return new RumpusAdminUserView(user, userFactory);
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'toString'");
    }
}
