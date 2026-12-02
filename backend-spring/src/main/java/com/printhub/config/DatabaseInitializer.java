package com.printhub.config;
import org.springframework.boot.*;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.*;
import org.springframework.jdbc.datasource.init.ScriptUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
@Component
@RequiredArgsConstructor
public class DatabaseInitializer implements ApplicationRunner {
    private final JdbcTemplate jdbc;
    @Override @Transactional
    public void run(ApplicationArguments args) {
        jdbc.execute((ConnectionCallback<Void>) connection -> {
            ScriptUtils.executeSqlScript(connection,new ClassPathResource("db/init.sql"));
            if (jdbc.queryForObject("SELECT COUNT(*) FROM categories FOR UPDATE",Long.class)==0) {
                ScriptUtils.executeSqlScript(connection,new ClassPathResource("db/seed.sql"));
            }
            return null;
        });
    }
}
