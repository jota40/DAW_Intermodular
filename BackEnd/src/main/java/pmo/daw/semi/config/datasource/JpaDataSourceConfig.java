package pmo.daw.semi.config.datasource;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableJpaRepositories(
    basePackages = "pmo.daw.semi.model.repository",
    entityManagerFactoryRef = "jpaEntityManagerFactory",
    transactionManagerRef = "jpaTransactionManager"
)
public class JpaDataSourceConfig {

    // DataSource usando HikariCP
    @Primary
    @Bean(name = "jpaDataSource")
    @ConfigurationProperties(prefix = "jpa.datasource")
    DataSource jpaDataSource() {
        return DataSourceBuilder.create().build();
    }

    // EntityManagerFactory
    @Primary
    @Bean(name = "jpaEntityManagerFactory")
    LocalContainerEntityManagerFactoryBean jpaEntityManagerFactory(
            EntityManagerFactoryBuilder builder) {
        return builder
                .dataSource(jpaDataSource())
                .packages("pmo.daw.semi.model.entities")
                .build();
    }

    // Transaction Manager
    @Primary
    @Bean(name = "jpaTransactionManager")
    PlatformTransactionManager jpaTransactionManager(
            final @Qualifier("jpaEntityManagerFactory") LocalContainerEntityManagerFactoryBean jpaEntityManagerFactory) {
        return new JpaTransactionManager(jpaEntityManagerFactory.getObject());
    }


    // Ejecutar script de datos tras la creación de tablas por JPA
    @Bean
    ApplicationRunner loadJpaData(@Qualifier("jpaDataSource") DataSource dataSource) {
        return args -> {
            ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
            populator.addScript(new ClassPathResource("data-jpa.sql"));
            populator.execute(dataSource);
        };
    }
}
