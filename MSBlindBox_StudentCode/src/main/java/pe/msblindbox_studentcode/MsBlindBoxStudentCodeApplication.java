package pe.msblindbox_studentcode;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsBlindBoxStudentCodeApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsBlindBoxStudentCodeApplication.class, args);
    }

}
