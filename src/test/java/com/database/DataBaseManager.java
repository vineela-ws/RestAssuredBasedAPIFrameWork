package com.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import com.api.utils.ConfigManager;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DataBaseManager {

	private static final String DB_URL = ConfigManager.getProperty("DB_URL");
	private static final String DB_USERNAME = ConfigManager.getProperty("DB_USER_NAME");
	private static final String DB_PASSWORD = ConfigManager.getProperty("DB_PASSWORD");
	private static final int MAXIMUM_POOL_SIZE = Integer.parseInt(ConfigManager.getProperty("MAXIMUM_POOL_SIZE"));
	private static final int MINIMUM_IDLE_COUNT = Integer.parseInt(ConfigManager.getProperty("MINIMUM_IDLE_COUNT"));
	private static final int CONNECTION_TIMEOUT_IN_SECS = Integer
			.parseInt(ConfigManager.getProperty("CONNECTION_TIMEOUT_IN_SECS"));
	private static final int IDLE_TIMEOUT_SECS = Integer.parseInt(ConfigManager.getProperty("IDLE_TIMEOUT_SECS"));
	private static final int MAX_LIFE_TIME_IN_MINS = Integer
			.parseInt(ConfigManager.getProperty("MAX_LIFE_TIME_IN_MINS"));
	private static final String HIKARI_CP_POOL_NAME = ConfigManager.getProperty("HIKARI_CP_POOL_NAME");
	private static HikariConfig hikariConfig;
	private volatile static HikariDataSource hikariDataSource;
	private volatile static Connection conn;

	private DataBaseManager() {

	}

	/*
	 * public synchronized static void createConnection() throws SQLException { if
	 * (conn == null) { // First check which all the parallel threads will enter
	 * synchronized (DataBaseManager.class) {
	 * 
	 * if (conn == null) { // Only and only for first connection request conn =
	 * DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD); }
	 * System.out.println(conn); } } }
	 */

	public static void intializePool() throws SQLException {

		if (hikariDataSource == null) { // First Check which all the parallel threads will enter

			synchronized (DataBaseManager.class) {

				if (hikariDataSource == null) { // ONLY and only for the first Connection Request

					HikariConfig hikariConfig = new HikariConfig();

					hikariConfig.setJdbcUrl(DB_URL);
					hikariConfig.setUsername(DB_USERNAME);
					hikariConfig.setPassword(DB_PASSWORD);

					hikariConfig.setMaximumPoolSize(MAXIMUM_POOL_SIZE);
					hikariConfig.setMinimumIdle(MINIMUM_IDLE_COUNT);

					hikariConfig.setConnectionTimeout(CONNECTION_TIMEOUT_IN_SECS * 1000); // 10 secs
					hikariConfig.setIdleTimeout(IDLE_TIMEOUT_SECS * 1000);

					hikariConfig.setMaxLifetime(MAX_LIFE_TIME_IN_MINS * 60 * 1000); // 30 MINS 30*60*1000

					hikariConfig.setPoolName(HIKARI_CP_POOL_NAME);

					hikariDataSource = new HikariDataSource(hikariConfig);
				}
			}
		}
	}

	public static Connection getConnection() throws SQLException {
		Connection connection = null;
		if (hikariDataSource == null) {
			intializePool(); // Automatic Initialization of HikariDataSource
		} else if (hikariDataSource.isClosed()) {
			throw new SQLException("Hikari Data Source is Closed");
		}

		connection = hikariDataSource.getConnection();
		return connection;
	}
}
