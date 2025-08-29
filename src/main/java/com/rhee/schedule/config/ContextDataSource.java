package com.rhee.schedule.config;

import javax.sql.DataSource;
import org.apache.commons.dbcp2.BasicDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

@Configuration// 아노 테이션 기반 트랜잭션 관리를 사용 합니다.// <tx:annotation-driven>@EnableTransactionManagement
@EnableTransactionManagement
public class ContextDataSource {
  @Bean(destroyMethod="close")  
  public DataSource dataSource() {
    BasicDataSource dataSource = new BasicDataSource();     
    dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");      
    dataSource.setUrl("jdbc:mysql://my8002.gabiadb.com:3306/rheelabdb?serverTimezone=UTC");     
    dataSource.setUsername("erer8100");        
    dataSource.setPassword("hyu1975981");        
    dataSource.setDefaultAutoCommit(false);     
    return dataSource;
   
  }
  @Bean 
  public DataSourceTransactionManager transactionManager() {
    return new DataSourceTransactionManager(dataSource()); 
  }
  
}
