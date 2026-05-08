package myapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyappApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyappApplication.class, args);
    }

    // only need when deploying springboot as WAR to an external servelt container
    // (tomcat standalone)
    /*
     * @Override
     * protected SpringApplicationBuilder configure(SpringApplicationBuilder
     * builder) {
     * return builder.sources(MyappApplication.class);
     * }
     */
}
