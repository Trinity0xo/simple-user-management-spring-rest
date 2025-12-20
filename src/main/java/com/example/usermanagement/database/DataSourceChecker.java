package com.example.usermanagement.database;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import javax.sql.DataSource;

@Component
public class DataSourceChecker {
    private final DataSource dataSource;

    public DataSourceChecker(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @PostConstruct
    public void testConnection() throws Exception {
        System.out.println("Datasource = " + dataSource.getConnection());
    }
}

