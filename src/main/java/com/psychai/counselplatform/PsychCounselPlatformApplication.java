package com.psychai.counselplatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {
        // 涓轰簡渚夸簬澶у寮€鍙戣皟璇曞拰閮ㄧ讲锛屽彇娑堟暟鎹簱鑷姩閰嶇疆锛岄渶瑕佷娇鐢?PgVector 鏃舵妸 DataSourceAutoConfiguration.class 鍒犻櫎
        DataSourceAutoConfiguration.class
})
public class PsychCounselPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(PsychCounselPlatformApplication.class, args);
    }

}
