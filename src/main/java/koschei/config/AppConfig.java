package koschei.config;

import koschei.models.Island2;
import koschei.models.Wood3;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("models")
public class AppConfig {

    @Bean
    public Island2 getIsland(Wood3 wood) {
        Island2 island = new Island2();
        island.setWood(wood);
        return island;
    }
}
