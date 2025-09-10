package com.huake.erp.erpbackend;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ERP后端应用启动类
 *
 * @author 杨海生
 * @since 2025-9-8
 */
@Slf4j
@SpringBootApplication
public class ErpBackendApplication implements CommandLineRunner {


    public static void main(String[] args) {
        SpringApplication.run(ErpBackendApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("初始化示例数据...");
        log.info("ERP后端应用启动完成！");
    }
}
