package com.college.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Map;

@Component
public class DbUtils implements ApplicationRunner {

    private static final Logger LOGGER = LoggerFactory.getLogger(DbUtils.class);

    private final JdbcTemplate jdbcTemplate;

    private Connection connection;
    public DbUtils(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(ApplicationArguments args) {
        try {
            Map<String, Object> connection = jdbcTemplate.queryForMap(
                    "SELECT current_database() AS database_name, current_schema() AS schema_name, current_user AS username");
            LOGGER.info("Connected to PostgreSQL: database={}, schema={}, user={}",
                    connection.get("database_name"), connection.get("schema_name"), connection.get("username"));
            this.connection = jdbcTemplate.getDataSource().getConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        LOGGER.info("-------------------------------");
        LOGGER.info("-------------------------------");
        LOGGER.info("-------------------------------");
        LOGGER.info("-------------------------------");
        LOGGER.info("-------------------------------");
    }



}
