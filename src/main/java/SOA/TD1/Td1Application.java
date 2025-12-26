package SOA.TD1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.webservices.WebServicesAutoConfiguration;
import org.springframework.boot.autoconfigure.webservices.client.WebServiceTemplateAutoConfiguration;

@SpringBootApplication(
        exclude = {
                WebServicesAutoConfiguration.class,
                WebServiceTemplateAutoConfiguration.class
        }
)
public class Td1Application {

    public static void main(String[] args) {
        SpringApplication.run(Td1Application.class, args);
    }
}
