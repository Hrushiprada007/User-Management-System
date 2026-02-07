
package in.hrushiit.util;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.util.Properties;

import javax.sql.DataSource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class ConnectionFactory {
	private static DataSource ds =null;
	
	public  static Connection getConnetion()throws Exception {
		if (ds == null) {
		FileInputStream fis = new FileInputStream(new File("D:\\Java and Adv Java Project\\06Dynamic_Login_RegistrationPage\\dbconfig.properties"));
		
		Properties p = new Properties();
		p.load(fis);
		String url = p.getProperty("db.url");
		String uname = p.getProperty("db.username");
		String pwd = p.getProperty("db.password");
		String driver =p.getProperty("db.driver");
		
		HikariConfig config = new HikariConfig();
		
		config.setUsername(uname);
		config.setPassword(pwd);
		config.setJdbcUrl(url);
		config.setDriverClassName(driver);
		
		
	   ds = new HikariDataSource(config);
	   }
		//Connection con =ds.getConnection();
		//return con;
		return ds.getConnection();
	}
}

