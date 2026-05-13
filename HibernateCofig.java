package com.pharmacy.config;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@EnableTransactionManagement
public class HibernateConfig {

    private final DataSource dataSource;

    public HibernateConfig(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Bean
    public LocalSessionFactoryBean sessionFactory() {

        LocalSessionFactoryBean sessionFactory =
                new LocalSessionFactoryBean();

        // Kết nối Database
        sessionFactory.setDataSource(dataSource);

        // Package chứa Entity
        sessionFactory.setPackagesToScan(
                "com.pharmacy.entity"
        );

        // Hibernate Properties
        Properties props = new Properties();

        // MySQL Dialect
        props.put(
                "hibernate.dialect",
                "org.hibernate.dialect.MySQL8Dialect"
        );

        // Tự động tạo/cập nhật bảng
        props.put(
                "hibernate.hbm2ddl.auto",
                "update"
        );

        // Hiển thị SQL
        props.put(
                "hibernate.show_sql",
                "true"
        );

        // Format SQL đẹp hơn
        props.put(
                "hibernate.format_sql",
                "true"
        );

        sessionFactory.setHibernateProperties(props);

        return sessionFactory;
    }
}