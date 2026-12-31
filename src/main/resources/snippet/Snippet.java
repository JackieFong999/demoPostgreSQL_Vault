package snippet;

public class Snippet {
	# Tell Spring Boot to use JBoss's Log4j2 context
	logging.log4j2.context.selector=org.apache.logging.log4j.core.async.AsyncLoggerContextSelector
	logging.config=classpath:log4j2-jboss.xml
	
	
	
	### For MariaDB setting
	# MariaDB Datasource Configuration
	spring.datasource.url=jdbc:mariadb://127.0.0.1:3307/dra
	spring.datasource.driver-class-name=org.mariadb.jdbc.Driver
	spring.datasource.username=root
	spring.datasource.password=Jungle99$
	
	# JPA Configuration
	spring.jpa.database-platform=org.hibernate.dialect.MariaDBDialect
	spring.jpa.show-sql=true
	
	# IMPORTANT: Disable schema generation - use existing table
	spring.jpa.hibernate.ddl-auto=validate
	
	# Disable data.sql initialization
	spring.sql.init.mode=never
}

