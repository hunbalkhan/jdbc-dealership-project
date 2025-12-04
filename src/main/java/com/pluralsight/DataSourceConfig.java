package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

public class DataSourceConfig {

    private static BasicDataSource dataSource;

    // If it doesn't exist yet, create it - If it exists, return it
    public static BasicDataSource getDataSource() {
        if (dataSource == null) {

            dataSource = new BasicDataSource();
            dataSource.setUrl("jdbc:mysql://localhost:3306/CarDealership");
            dataSource.setUsername("root");
            dataSource.setPassword("yearup");
        }
        return dataSource;
    }



}
