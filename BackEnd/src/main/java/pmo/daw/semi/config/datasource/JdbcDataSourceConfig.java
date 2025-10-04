	package pmo.daw.semi.config.datasource;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;

@Configuration
public class JdbcDataSourceConfig {

    @Bean(name = "jdbcDataSource")
    @ConfigurationProperties(prefix = "jdbc.datasource")
    DataSource jdbcDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean
    JdbcTemplate jdbcTemplate(@Qualifier("jdbcDataSource") DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }

    // Carga de scripts después de que la app esté lista
    @Bean
    ApplicationRunner loadJdbcScripts(@Qualifier("jdbcDataSource") DataSource dataSource) {
        return args -> {
            ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
            populator.addScript(new ClassPathResource("schema-jdbc.sql"));
            populator.addScript(new ClassPathResource("data-jdbc.sql"));
            populator.execute(dataSource);
        };
    }
}
